

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JSpinner;
import javax.swing.JList;
import javax.swing.JOptionPane;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class GUIPRACTICAJAVAGITSINCMD  extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField text_buscar;
	private JTextField text_agregar;
	private JList list; 
	private MANEJALIBRO libro1 = new MANEJALIBRO(); 
	private DefaultListModel modeloNombre = new DefaultListModel();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					GUIPRACTICAJAVAGITSINCMD  frame = new GUIPRACTICAJAVAGITSINCMD ();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
//
	/**
	 * Create the frame.
	 */
	public GUIPRACTICAJAVAGITSINCMD () {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		text_buscar = new JTextField();
		text_buscar.setBounds(33, 21, 199, 19);
		contentPane.add(text_buscar);
		text_buscar.setColumns(10);
		
		JButton btn_buscar = new JButton("BUSCAR LIBRO");
		btn_buscar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String nombre = text_buscar.getText();
		        if (libro1.buscar(nombre)) {
		            JOptionPane.showMessageDialog(btn_buscar, "El libro '" + nombre + "' está en el inventario.");
		        } else {
		            JOptionPane.showMessageDialog(btn_buscar, "El libro '" + nombre + "' NO está en el inventario.");
		        }
			}
		});
		//
		btn_buscar.setBounds(251, 20, 175, 20);
		contentPane.add(btn_buscar);
		
		text_agregar = new JTextField();
		text_agregar.setColumns(10);
		text_agregar.setBounds(33, 63, 199, 19);
		contentPane.add(text_agregar);
		
		JButton btn_agregar = new JButton("AGREGAR");
		btn_agregar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String nombre = text_agregar.getText();
		        if (!nombre.isEmpty()) {
		            if (libro1.insertarOrdenado(nombre)) {
		                JOptionPane.showMessageDialog(btn_agregar, "Libro agregado");
		                text_agregar.setText("");
		            } else {
		                JOptionPane.showMessageDialog(btn_agregar, "El libro ya existe");
		            }
		            }
			}
		});
		btn_agregar.setBounds(251, 62, 175, 20);
		contentPane.add(btn_agregar);
		
		JButton btn_mostrar = new JButton("MOSTRAR LIBROS");
		btn_mostrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				modeloNombre.clear();
		        libro1.recorreLista(modeloNombre);
		        list.setModel(modeloNombre);
			}
		});
		btn_mostrar.setBounds(124, 106, 175, 20);
		contentPane.add(btn_mostrar);
		
		list = new JList(modeloNombre);
		list.setBounds(124, 136, 175, 117);
		contentPane.add(list);

	}
}
