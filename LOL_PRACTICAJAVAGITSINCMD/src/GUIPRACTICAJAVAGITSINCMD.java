import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JList;
import javax.swing.ListModel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class GUIPRACTICAJAVAGITSINCMD extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;
	private JTextField textField_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					GUIPRACTICAJAVAGITSINCMD frame = new GUIPRACTICAJAVAGITSINCMD();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public GUIPRACTICAJAVAGITSINCMD() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		textField = new JTextField();
		textField.setColumns(10);
		textField.setBounds(22, 11, 199, 19);
		contentPane.add(textField);
		
		JButton btn_buscar = new JButton("BUSCAR LIBRO");
		btn_buscar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btn_buscar.setBounds(240, 10, 175, 20);
		contentPane.add(btn_buscar);
		
		textField_1 = new JTextField();
		textField_1.setColumns(10);
		textField_1.setBounds(22, 53, 199, 19);
		contentPane.add(textField_1);
		
		JButton btn_agregar = new JButton("AGREGAR");
		btn_agregar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btn_agregar.setBounds(240, 52, 175, 20);
		contentPane.add(btn_agregar);
		
		JButton btn_mostrar = new JButton("MOSTRAR LIBROS");
		btn_mostrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btn_mostrar.setBounds(113, 96, 175, 20);
		contentPane.add(btn_mostrar);
		
		JList list = new JList();
		list.setBounds(113, 126, 175, 117);
		contentPane.add(list);

	}

}
