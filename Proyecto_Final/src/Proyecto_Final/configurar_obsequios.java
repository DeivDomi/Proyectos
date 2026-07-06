package Proyecto_Final;

import java.awt.EventQueue;

import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JOptionPane;

public class configurar_obsequios extends JInternalFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	private JLabel lblNewLabel_2;
	private JTextField txtObsequio1;
	private JTextField txtObsequio2;
	private JTextField txtObsequio3;
	private JButton btnNewButton;
	private JButton btnNewButton_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					configurar_obsequios frame = new configurar_obsequios();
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
	public configurar_obsequios() {
		setIconifiable(true);
		setClosable(true);
		setTitle("Configurar obsequios");
		setBounds(100, 100, 509, 172);
		getContentPane().setLayout(null);
		
		lblNewLabel = new JLabel("1 unidad");
		lblNewLabel.setBounds(10, 26, 49, 14);
		getContentPane().add(lblNewLabel);
		
		lblNewLabel_1 = new JLabel("2 a 5 unidades");
		lblNewLabel_1.setBounds(10, 62, 96, 14);
		getContentPane().add(lblNewLabel_1);
		
		lblNewLabel_2 = new JLabel("6 a mas unidades");
		lblNewLabel_2.setBounds(10, 98, 96, 14);
		getContentPane().add(lblNewLabel_2);
		
		txtObsequio1 = new JTextField();
		txtObsequio1.setBounds(167, 23, 96, 20);
		getContentPane().add(txtObsequio1);
		txtObsequio1.setColumns(10);
		
		txtObsequio2 = new JTextField();
		txtObsequio2.setBounds(177, 60, 96, 20);
		getContentPane().add(txtObsequio2);
		txtObsequio2.setColumns(10);
		
		txtObsequio3 = new JTextField();
		txtObsequio3.setBounds(167, 98, 96, 20);
		getContentPane().add(txtObsequio3);
		txtObsequio3.setColumns(10);
		
		btnNewButton = new JButton("Aceptar");
		btnNewButton.addActionListener(this);
		btnNewButton.setBounds(380, 22, 89, 23);
		getContentPane().add(btnNewButton);
		
		btnNewButton_1 = new JButton("Cancelar");
		btnNewButton_1.addActionListener(this);
		btnNewButton_1.setBounds(380, 58, 89, 23);
		getContentPane().add(btnNewButton_1);
		
		//Estamos Mostrado los obsequios al cargar la ventana
		txtObsequio1.setText(""+MainFrame.obsequio1);
		txtObsequio2.setText(""+MainFrame.obsequio2);
		txtObsequio3.setText(""+MainFrame.obsequio3);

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
		//Estamos Grabando los nuevos obsequios
		MainFrame.obsequio1 = (txtObsequio1.getText());
		MainFrame.obsequio2 = (txtObsequio2.getText());
		MainFrame.obsequio3 = (txtObsequio3.getText());
		//Estamos Mostrando aviso de cambio realizado
		JOptionPane.showInternalMessageDialog(null, "Cambio Realizado con Éxito", "Aviso" , 1, null);
		dispose();
	}
	protected void actionPerformedBtnNewButton_1(ActionEvent e) {
		dispose();
	}
}
