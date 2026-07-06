package Proyecto_Final;

import java.awt.EventQueue;

import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class configurar_cantidad_optima extends JInternalFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JLabel lblNewLabel;
	private JTextField txtCantidadOptima;
	private JButton btnNewButton;
	private JButton btnNewButton_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					configurar_cantidad_optima frame = new configurar_cantidad_optima();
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
	public configurar_cantidad_optima() {
		setIconifiable(true);
		setClosable(true);
		setTitle("Configurar cantidad optima");
		setBounds(100, 100, 529, 121);
		getContentPane().setLayout(null);
		
		lblNewLabel = new JLabel("Cantidad optima de unidades vendidas");
		lblNewLabel.setBounds(10, 21, 214, 14);
		getContentPane().add(lblNewLabel);
		
		txtCantidadOptima = new JTextField();
		txtCantidadOptima.setBounds(247, 18, 74, 20);
		getContentPane().add(txtCantidadOptima);
		txtCantidadOptima.setColumns(10);
		
		btnNewButton = new JButton("Aceptar");
		btnNewButton.addActionListener(this);
		btnNewButton.setBounds(393, 17, 89, 23);
		getContentPane().add(btnNewButton);
		
		btnNewButton_1 = new JButton("Cancelar");
		btnNewButton_1.addActionListener(this);
		btnNewButton_1.setBounds(393, 51, 89, 23);
		getContentPane().add(btnNewButton_1);
		
		//Estamos Mostrando valores
		txtCantidadOptima.setText(""+ MainFrame.cantidadOptima);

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
		//Estamos Grabando la cantidad optima
		MainFrame.cantidadOptima = Integer.parseInt(txtCantidadOptima.getText());
		//Estamos Mostrando aviso de cambio realizado
		JOptionPane.showInternalMessageDialog(null, "Cambio Realizado con Éxito", "Aviso" , 1, null);
		dispose();
	}
	protected void actionPerformedBtnNewButton_1(ActionEvent e) {
		dispose();
	}
}
