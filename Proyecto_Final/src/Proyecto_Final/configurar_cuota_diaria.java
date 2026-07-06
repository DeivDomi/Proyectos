package Proyecto_Final;

import java.awt.EventQueue;

import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class configurar_cuota_diaria extends JInternalFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JLabel lblNewLabel;
	private JTextField txtCuotaDiaria;
	private JButton btnNewButton;
	private JButton btnNewButton_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					configurar_cuota_diaria frame = new configurar_cuota_diaria();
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
	public configurar_cuota_diaria() {
		setIconifiable(true);
		setClosable(true);
		setTitle("Configurar cuota diaria");
		setBounds(100, 100, 489, 132);
		getContentPane().setLayout(null);
		
		lblNewLabel = new JLabel("Cuota diaria esperada (S/.)");
		lblNewLabel.setBounds(10, 17, 156, 14);
		getContentPane().add(lblNewLabel);
		
		txtCuotaDiaria = new JTextField();
		txtCuotaDiaria.setBounds(176, 14, 96, 20);
		getContentPane().add(txtCuotaDiaria);
		txtCuotaDiaria.setColumns(10);
		
		btnNewButton = new JButton("Aceptar");
		btnNewButton.addActionListener(this);
		btnNewButton.setBounds(329, 11, 89, 23);
		getContentPane().add(btnNewButton);
		
		btnNewButton_1 = new JButton("Cancelar");
		btnNewButton_1.addActionListener(this);
		btnNewButton_1.setBounds(329, 45, 89, 23);
		getContentPane().add(btnNewButton_1);
		
		//Estamos Mostrando valores cuota diaria
		txtCuotaDiaria.setText(""+MainFrame.cuotaDiaria);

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
		//Estamos Grabando cuota diaria
		MainFrame.cuotaDiaria = Double.parseDouble(txtCuotaDiaria.getText());
		//Estamos Mostrando aviso de cambio realizado
		JOptionPane.showInternalMessageDialog(null, "Cambio Realizado con Éxito", "Aviso" , 1, null);
		dispose();
	}
	protected void actionPerformedBtnNewButton_1(ActionEvent e) {
		dispose();
	}
}
