package view;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import model.QLSVModel;
import model.ThiSinh;
import model.Tinh;

import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JSeparator;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.sql.Date;
import java.util.ArrayList;
import java.awt.event.ActionEvent;
import javax.swing.JComboBox;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;

import controller.QLSVController;

import javax.swing.JRadioButton;

public class QLSVView extends JFrame {

	private JPanel contentPane;
	public QLSVModel model;
	public JTextField textField_1;
	public JTable table;
	public JTextField textField_ID1;
	public JTextField textField_HovaTen;
	public JTextField textField_NgaySinh;
	public JTextField textField_Mon1;
	public JTextField textField_Mon2;
	public JTextField textField_Mon3;
	public ButtonGroup btn_gioiTinh;
	public JComboBox comboBox_QueQuan_1;
	private JTable model_table;
	public JRadioButton radioButton_Nam;
	public JRadioButton radioButton_Nữ;
	


	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					QLSVView frame = new QLSVView();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public QLSVView() {
		this.model = new QLSVModel();
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 594, 538);
		
		ActionListener actionListener = new QLSVController(this);  
		
		JMenuBar menuBar_1 = new JMenuBar();
		setJMenuBar(menuBar_1);
		
		JMenu menuFile = new JMenu("File");
		menuBar_1.add(menuFile);
		
		JMenuItem menuOpen = new JMenuItem("OPen");
		menuFile.add(menuOpen);
		
		JMenuItem menuClose = new JMenuItem("Close");
		menuFile.add(menuClose);
		
		JSeparator separator = new JSeparator();
		menuFile.add(separator);
		
		JMenuItem menuExit = new JMenuItem("Exit");
		menuFile.add(menuExit);
		
		JMenu menuAbout = new JMenu("About");
		menuBar_1.add(menuAbout);
		
		JMenuItem mntmNewMenuItem = new JMenuItem("About Me");
		menuAbout.add(mntmNewMenuItem);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel label_QueQuan = new JLabel("Quê Quán");
		label_QueQuan.setBounds(10, 11, 58, 27);
		contentPane.add(label_QueQuan);
		
		JLabel label_MaThiSinh = new JLabel("Mã Thí Sinh");
		label_MaThiSinh.setBounds(215, 11, 125, 27);
		contentPane.add(label_MaThiSinh);
		
		textField_1 = new JTextField();
		textField_1.setColumns(10);
		textField_1.setBounds(294, 11, 208, 27);
		contentPane.add(textField_1);
		
		JButton btnNewButton = new JButton("Tìm");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnNewButton.setFont(new Font("Tahoma", Font.PLAIN, 12));
		btnNewButton.setBounds(512, 10, 58, 28);
		contentPane.add(btnNewButton);
		
		JComboBox comboBox_QueQuan = new JComboBox();
		ArrayList<Tinh> listTinh_1 = Tinh.getDSTinh();
		comboBox_QueQuan.addItem(""); //Để rỗng lựa chọn
		for (Tinh tinh : listTinh_1) {
			comboBox_QueQuan.addItem(tinh.getTenTinh());
		}
		comboBox_QueQuan.setBounds(82, 11, 123, 27);
		contentPane.add(comboBox_QueQuan);
		
		JSeparator separator_1 = new JSeparator();
		separator_1.setBounds(20, 53, 550, 2);
		contentPane.add(separator_1);
		
		JLabel lblDanhSchTh = new JLabel("Danh Sách Thí Sinh");
		lblDanhSchTh.setBounds(10, 66, 115, 27);
		contentPane.add(lblDanhSchTh);
		
		table = new JTable();
		table.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"M\u00E3 Th\u00ED Sinh", "H\u1ECD T\u00EAn", "Qu\u00EA Qu\u00E1n","Ngày sinh", "Gi\u1EDBi T\u00EDnh", "\u0110i\u1EC3m 1", "\u0110i\u1EC3m 2", "\u0110i\u1EC3m 3",
			}
		));

		
		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBounds(10, 91, 560, 145);
		contentPane.add(scrollPane);
		
		JSeparator separator_1_1 = new JSeparator();
		separator_1_1.setBounds(10, 247, 560, 2);
		contentPane.add(separator_1_1);
		
		JLabel label_QueQuan_1 = new JLabel("Thông Tin Thí Sinh");
		label_QueQuan_1.setBounds(10, 247, 125, 27);
		contentPane.add(label_QueQuan_1);
		
		JLabel label_MaThiSinh_1 = new JLabel("Mã Thí Sinh");
		label_MaThiSinh_1.setBounds(10, 271, 109, 27);
		contentPane.add(label_MaThiSinh_1);
		
		textField_ID1 = new JTextField();
		textField_ID1.setColumns(10);
		textField_ID1.setBounds(99, 271, 96, 20);
		contentPane.add(textField_ID1);
		
		JLabel label_HovaTen = new JLabel("Họ và Tên");
		label_HovaTen.setBounds(10, 309, 85, 27);
		contentPane.add(label_HovaTen);
		
		textField_HovaTen = new JTextField();
		textField_HovaTen.setColumns(10);
		textField_HovaTen.setBounds(99, 309, 96, 20);
		contentPane.add(textField_HovaTen);
		
		JLabel label_HovaTen_1 = new JLabel("Quê Quán");
		label_HovaTen_1.setBounds(10, 347, 85, 27);
		contentPane.add(label_HovaTen_1);
		
		comboBox_QueQuan_1 = new JComboBox();
		ArrayList<Tinh> listTinh_2 = Tinh.getDSTinh();
		comboBox_QueQuan_1.addItem(""); //Để rỗng lựa chọn
		for (Tinh tinh : listTinh_2) {
			comboBox_QueQuan_1.addItem(tinh.getTenTinh());
		}
		
		comboBox_QueQuan_1.setBounds(99, 347, 96, 22);
		contentPane.add(comboBox_QueQuan_1);
		
		JLabel label_NgaySinh = new JLabel("Ngày Sinh");
		label_NgaySinh.setBounds(10, 385, 85, 27);
		contentPane.add(label_NgaySinh);
		
		textField_NgaySinh = new JTextField();
		textField_NgaySinh.setColumns(10);
		textField_NgaySinh.setBounds(99, 385, 96, 20);
		contentPane.add(textField_NgaySinh);
		
		JLabel labe_GioiTinh = new JLabel("Giới Tính");
		labe_GioiTinh.setBounds(218, 271, 69, 27);
		contentPane.add(labe_GioiTinh);
		
		radioButton_Nam = new JRadioButton("Nam");
		radioButton_Nam.setBounds(290, 273, 71, 22);
		contentPane.add(radioButton_Nam);
		
		radioButton_Nữ = new JRadioButton("Nữ");
		radioButton_Nữ.setBounds(363, 273, 75, 22);
		contentPane.add(radioButton_Nữ);
		
        btn_gioiTinh = new ButtonGroup();
		btn_gioiTinh.add(radioButton_Nam);
		btn_gioiTinh.add(radioButton_Nữ);
		
		JLabel label_Mon1 = new JLabel("Môn 1");
		label_Mon1.setBounds(218, 309, 85, 27);
		contentPane.add(label_Mon1);
		
		textField_Mon1 = new JTextField();
		textField_Mon1.setColumns(10);
		textField_Mon1.setBounds(307, 312, 96, 20);
		contentPane.add(textField_Mon1);
		
		JLabel label_Mon2 = new JLabel("Môn 2");
		label_Mon2.setBounds(218, 347, 85, 27);
		contentPane.add(label_Mon2);
		
		textField_Mon2 = new JTextField();
		textField_Mon2.setColumns(10);
		textField_Mon2.setBounds(307, 350, 96, 20);
		contentPane.add(textField_Mon2);
		
		JLabel label_Mon3 = new JLabel("Môn 3");
		label_Mon3.setBounds(218, 385, 85, 27);
		contentPane.add(label_Mon3);
		
		textField_Mon3 = new JTextField();
		textField_Mon3.setColumns(10);
		textField_Mon3.setBounds(307, 385, 96, 20);
		contentPane.add(textField_Mon3);
		
		JButton btnInsert = new JButton("Insert");
		btnInsert.addActionListener(actionListener);
		btnInsert.setFont(new Font("Tahoma", Font.PLAIN, 12));
		btnInsert.setBounds(10, 431, 78, 23);
		contentPane.add(btnInsert);
		
		JButton btnUpdate = new JButton("Update");
		btnUpdate.addActionListener(actionListener);
		btnUpdate.setFont(new Font("Tahoma", Font.PLAIN, 12));
		btnUpdate.setBounds(98, 431, 81, 23);
		contentPane.add(btnUpdate);
		
		JButton btnDelete = new JButton("Delete");
		btnDelete.addActionListener(actionListener);
		btnDelete.setFont(new Font("Tahoma", Font.PLAIN, 12));
		btnDelete.setBounds(189, 431, 84, 23);
		contentPane.add(btnDelete);
		
		JButton btnSave = new JButton("Save");
		btnSave.addActionListener(actionListener);
		btnSave.setFont(new Font("Tahoma", Font.PLAIN, 12));
		btnSave.setBounds(283, 431, 78, 23);
		contentPane.add(btnSave);
		
		JButton btnCancel = new JButton("Cancel");
		btnCancel.addActionListener(actionListener);
		btnCancel.setFont(new Font("Tahoma", Font.PLAIN, 12));
		btnCancel.setBounds(371, 431, 85, 23);
		contentPane.add(btnCancel);
		
		JSeparator separator_1_1_1 = new JSeparator();
		separator_1_1_1.setBounds(0, 423, 570, 2);
		contentPane.add(separator_1_1_1);
		
		this.setVisible(true);

	}

	public void xoaForm() {
		textField_1.setText("");
		textField_ID1.setText("");
		textField_HovaTen.setText("");
		textField_NgaySinh.setText("");
		textField_Mon1.setText("");
		textField_Mon2.setText("");
		textField_Mon3.setText("");
		comboBox_QueQuan_1.setSelectedIndex(-1);
		btn_gioiTinh.clearSelection();
		
		
	}

	public void insertOrUpdateThiSinh(ThiSinh ts) {
	    DefaultTableModel model_table = (DefaultTableModel) table.getModel();

	    if(this.model.kiemTraTonTai(ts)) {
	        // ✅ ĐÃ TỒN TẠI → UPDATE
	        this.model.update(ts);

	        int soLuongDong = model_table.getRowCount();
	        for (int i = 0; i < soLuongDong; i++) {
	            String id = model_table.getValueAt(i, 0) + "";
	            if(id.equals(ts.getMaThiSinh() + "")) {
	                model_table.setValueAt(ts.getMaThiSinh()+"", i, 0);
	                model_table.setValueAt(ts.getTenThiSinh()+"", i, 1);
	                model_table.setValueAt(ts.getQueQuan().getTenTinh()+"", i, 2);
	                model_table.setValueAt(ts.getNgaySinh().toString()+"", i, 3);
	                model_table.setValueAt(ts.isGioiTinh()?"Nam":"Nữ", i, 4);
	                model_table.setValueAt(ts.getDiemMon1()+"", i, 5);
	                model_table.setValueAt(ts.getDiemMon2()+"", i, 6);
	                model_table.setValueAt(ts.getDiemMon3()+"", i, 7);
	                break;
	            }
	        }

	    } else {
	        // ✅ CHƯA TỒN TẠI → INSERT
	        this.model.insert(ts);

	        model_table.addRow(new Object[]{
	            ts.getMaThiSinh()+"",
	            ts.getTenThiSinh(),
	            ts.getQueQuan().getTenTinh(),
	            ts.getNgaySinh().toString(),
	            (ts.isGioiTinh()?"Nam":"Nữ"),
	            ts.getDiemMon1()+"",
	            ts.getDiemMon2()+"",
	            ts.getDiemMon3()+"",
	        });
	    }
	}

	public void updateThiSinh(ThiSinh ts) {
		
		
	}

	public void hienThiThongTinThiSinhDaChon() {
	    DefaultTableModel model_table = (DefaultTableModel) table.getModel();
	    int i_row = table.getSelectedRow();

	    if (i_row == -1) {
	        JOptionPane.showMessageDialog(this, "Vui lòng chọn 1 dòng trước!");
	        return;
	    }

	    int maThiSinh = Integer.valueOf(model_table.getValueAt(i_row, 0)+"");
	    String tenThiSinh = model_table.getValueAt(i_row, 1)+ "";
	    Tinh tinh = Tinh.getTinhByTen(model_table.getValueAt(i_row, 2)+ "");
	    String s_ngaySinh = model_table.getValueAt(i_row, 3)+ "";
	    Date ngaySinh = Date.valueOf(s_ngaySinh);

	    String textGioiTinh = model_table.getValueAt(i_row, 4)+ "";
	    Boolean gioiTinh = textGioiTinh.equals("Nam");

	    float diemMon1 = Float.valueOf(model_table.getValueAt(i_row, 5)+ "");
	    float diemMon2 = Float.valueOf(model_table.getValueAt(i_row, 6)+ "");
	    float diemMon3 = Float.valueOf(model_table.getValueAt(i_row, 7)+ "");

	    this.textField_ID1.setText(maThiSinh+ "");
	    this.textField_HovaTen.setText(tenThiSinh);
	    this.comboBox_QueQuan_1.setSelectedItem(tinh.getTenTinh());
	    this.textField_NgaySinh.setText(ngaySinh+ "");

	    if (gioiTinh) {
	        radioButton_Nam.setSelected(true);
	    }else{
	    	radioButton_Nữ.setSelected(true);
	    }
	
	    this.textField_Mon1.setText(diemMon1+ "");
	    this.textField_Mon2.setText(diemMon2+ "");
	    this.textField_Mon3.setText(diemMon3+ "");
	}
}
