package Proyecto_Final;

import java.awt.EventQueue;

import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JOptionPane;

public class configurar_descuentos extends JInternalFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	private JLabel lblNewLabel_2;
	private JLabel lblNewLabel_3;
	private JTextField txtDsc1;
	private JTextField txtDsc2;
	private JTextField txtDsc3;
	private JTextField txtDsc4;
	private JLabel lblNewLabel_4;
	private JLabel lblNewLabel_5;
	private JLabel lblNewLabel_6;
	private JLabel lblNewLabel_7;
	private JButton btnNewButton;
	private JButton btnNewButton_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					configurar_descuentos frame = new configurar_descuentos();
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
	public configurar_descuentos() {
		setIconifiable(true);
		setClosable(true);
		setTitle("Configurar porcentaje de descuentos");
		setBounds(100, 100, 595, 227);
		getContentPane().setLayout(null);
		
		lblNewLabel = new JLabel("1 a 5 unidades");
		lblNewLabel.setBounds(10, 33, 83, 14);
		getContentPane().add(lblNewLabel);
		
		lblNewLabel_1 = new JLabel("6 a 10 unidades");
		lblNewLabel_1.setBounds(10, 72, 83, 14);
		getContentPane().add(lblNewLabel_1);
		
		lblNewLabel_2 = new JLabel("11 a 15 unidades");
		lblNewLabel_2.setBounds(10, 113, 104, 14);
		getContentPane().add(lblNewLabel_2);
		
		lblNewLabel_3 = new JLabel("Mas de 15 unidades");
		lblNewLabel_3.setBounds(10, 152, 104, 14);
		getContentPane().add(lblNewLabel_3);
		
		txtDsc1 = new JTextField();
		txtDsc1.setBounds(146, 30, 96, 20);
		getContentPane().add(txtDsc1);
		txtDsc1.setColumns(10);
		
		txtDsc2 = new JTextField();
		txtDsc2.setBounds(146, 72, 96, 20);
		getContentPane().add(txtDsc2);
		txtDsc2.setColumns(10);
		
		txtDsc3 = new JTextField();
		txtDsc3.setBounds(146, 110, 96, 20);
		getContentPane().add(txtDsc3);
		txtDsc3.setColumns(10);
		
		txtDsc4 = new JTextField();
		txtDsc4.setBounds(146, 149, 96, 20);
		getContentPane().add(txtDsc4);
		txtDsc4.setColumns(10);
		
		lblNewLabel_4 = new JLabel("%");
		lblNewLabel_4.setBounds(252, 33, 49, 14);
		getContentPane().add(lblNewLabel_4);
		
		lblNewLabel_5 = new JLabel("%");
		lblNewLabel_5.setBounds(252, 72, 49, 14);
		getContentPane().add(lblNewLabel_5);
		
		lblNewLabel_6 = new JLabel("%");
		lblNewLabel_6.setBounds(252, 113, 49, 14);
		getContentPane().add(lblNewLabel_6);
		
		lblNewLabel_7 = new JLabel("%");
		lblNewLabel_7.setBounds(252, 152, 49, 14);
		getContentPane().add(lblNewLabel_7);
		
		//Mostrando los valores de los porcentjaes al cargar la ventana
		txtDsc1.setText(""+MainFrame.porcentaje1);
		txtDsc2.setText(""+MainFrame.porcentaje2);
		txtDsc3.setText(""+MainFrame.porcentaje3);
		txtDsc4.setText(""+MainFrame.porcentaje4);
		
		btnNewButton = new JButton("Aceptar");
		btnNewButton.addActionListener(this);
		btnNewButton.setBounds(467, 29, 89, 23);
		getContentPane().add(btnNewButton);
		
		btnNewButton_1 = new JButton("Cancelar");
		btnNewButton_1.addActionListener(this);
		btnNewButton_1.setBounds(467, 68, 89, 23);
		getContentPane().add(btnNewButton_1);

	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnNewButton_1) {
			actionPerformedBtnNewButton_1(e);
		}
		if (e.getSource() == btnNewButton) {
			actionPerformedBtnNewButton(e);
		}
	}
	protected void actionPerformedBtnNewButton(ActionEvent e) {
		//Grabando los valores de los porcentajes Nuevos en las variables globales
		MainFrame.porcentaje1 = Double.parseDouble(txtDsc1.getText());
		MainFrame.porcentaje2 = Double.parseDouble(txtDsc2.getText());
		MainFrame.porcentaje3 = Double.parseDouble(txtDsc3.getText());
		MainFrame.porcentaje4 = Double.parseDouble(txtDsc4.getText());
		
		//Mostrando aviso de cambio realizado
		JOptionPane.showInternalMessageDialog(null, "Cambio Realizado con Éxito", "Aviso" , 1, null);
		dispose();
	}
	protected void actionPerformedBtnNewButton_1(ActionEvent e) {
		dispose();
	}
}
