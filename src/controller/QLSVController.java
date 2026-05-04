package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Date;

import javax.swing.JOptionPane;

import model.ThiSinh;
import model.Tinh;
import view.QLSVView;

public class QLSVController implements ActionListener {
	public QLSVView view;

	public QLSVController(QLSVView view) {
		this.view = view;
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		String cm = e.getActionCommand();
		JOptionPane.showMessageDialog(view, "Bạn vừa nhấn vào: " + cm);
		if (cm.equals("Insert")) {
			this.view.xoaForm();
			this.view.model.setLuaChon("Insert");
		} else if (cm.equals("Save")) {
			try {

				// ===== VALIDATE =====
				if (this.view.textField_ID1.getText().trim().isEmpty()
						|| this.view.textField_HovaTen.getText().trim().isEmpty()
						|| this.view.textField_NgaySinh.getText().trim().isEmpty()
						|| this.view.textField_Mon1.getText().trim().isEmpty()
						|| this.view.textField_Mon2.getText().trim().isEmpty()
						|| this.view.textField_Mon3.getText().trim().isEmpty()) {

					JOptionPane.showMessageDialog(view, "Vui lòng nhập đầy đủ thông tin!");
					return;
				}

				// ===== VALIDATE QUÊ QUÁN =====
				int index = this.view.comboBox_QueQuan_1.getSelectedIndex();
				if (index <= 0) {
					JOptionPane.showMessageDialog(view, "Vui lòng chọn quê quán!");
					return;
				}

				// ===== VALIDATE GIỚI TÍNH =====
				if (!this.view.radioButton_Nam.isSelected() && !this.view.radioButton_Nữ.isSelected()) {
					JOptionPane.showMessageDialog(view, "Vui lòng chọn giới tính!");
					return;
				}

				// ===== PARSE DỮ LIỆU =====
				int maThiSinh = Integer.parseInt(this.view.textField_ID1.getText());
				String tenThiSinh = this.view.textField_HovaTen.getText();

				Tinh tinh = Tinh.getTinhById(index - 1);

				// 👉 DATE (bắt lỗi riêng)
				Date ngaySinh;
				try {
					ngaySinh = Date.valueOf(this.view.textField_NgaySinh.getText());
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(view, "Ngày sinh phải đúng định dạng yyyy-MM-dd!");
					return;
				}

				Boolean gioiTinh = this.view.radioButton_Nam.isSelected();

				// 👉 ĐIỂM (bắt lỗi riêng)
				float diemMon1, diemMon2, diemMon3;
				try {
					diemMon1 = Float.parseFloat(this.view.textField_Mon1.getText());
					diemMon2 = Float.parseFloat(this.view.textField_Mon2.getText());
					diemMon3 = Float.parseFloat(this.view.textField_Mon3.getText());
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(view, "Điểm phải là số!");
					return;
				}

				// 👉 CHECK ĐIỂM HỢP LỆ
				if (diemMon1 < 0 || diemMon1 > 10 || diemMon2 < 0 || diemMon2 > 10 || diemMon3 < 0 || diemMon3 > 10) {

					JOptionPane.showMessageDialog(view, "Điểm phải từ 0 đến 10!");
					return;
				}

				// ===== TẠO OBJECT =====
				ThiSinh ts = new ThiSinh(maThiSinh, tenThiSinh, tinh, ngaySinh, gioiTinh, diemMon1, diemMon2, diemMon3);
				// ===== CHECK TRÙNG ID =====
				/*🔥 Khi nào điều kiện này chạy?
				  ✅ CASE 1: Insert + ID trùng → CHẶN
				 */
				if (this.view.model.kiemTraTonTai(ts) && this.view.model.getLuaChon().equals("Insert")) {
					JOptionPane.showMessageDialog(view, "Mã thí sinh đã tồn tại!");
					return;
				}
				this.view.insertOrUpdateThiSinh(ts);

				JOptionPane.showMessageDialog(view, "Lưu thành công!");

			} catch (NumberFormatException e2) {
				JOptionPane.showMessageDialog(view, "Mã thí sinh phải là số!");
			} catch (Exception e2) {
				JOptionPane.showMessageDialog(view, "Có lỗi xảy ra!");
				e2.printStackTrace();
			}
		} else if (cm.equals("Update")) {
			this.view.hienThiThongTinThiSinhDaChon();
			this.view.model.setLuaChon("Update");
		}
	}
}
