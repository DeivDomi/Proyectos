package Proyecto_Final;

import java.awt.EventQueue;

import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ItemListener;
import java.awt.event.ItemEvent;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;

public class modificar_cocina extends JInternalFrame implements ItemListener, ActionListener {

	private static final long serialVersionUID = 1L;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	private JLabel lblNewLabel_2;
	private JLabel lblNewLabel_3;
	private JLabel lblNewLabel_4;
	private JLabel lblNewLabel_5;
	private JComboBox cboModelo;
	private JTextField txtPrecio;
	private JTextField txtAncho;
	private JTextField txtAlto;
	private JTextField txtFondo;
	private JTextField txtQuemadores;
	private JButton btnCerrar;
	private JButton btnGrabar;
	

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					modificar_cocina frame = new modificar_cocina();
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
	public modificar_cocina() {
		setClosable(true);
		setTitle("Modificar cocina");
		setBounds(100, 100, 530, 302);
		getContentPane().setLayout(null);
		
		lblNewLabel = new JLabel("Quemadores");
		lblNewLabel.setBounds(10, 227, 77, 14);
		getContentPane().add(lblNewLabel);
		
		lblNewLabel_1 = new JLabel("Fondo (cm)");
		lblNewLabel_1.setBounds(10, 187, 77, 14);
		getContentPane().add(lblNewLabel_1);
		
		lblNewLabel_2 = new JLabel("Alto (cm)");
		lblNewLabel_2.setBounds(10, 147, 77, 14);
		getContentPane().add(lblNewLabel_2);
		
		lblNewLabel_3 = new JLabel("Ancho (cm)");
		lblNewLabel_3.setBounds(10, 107, 77, 14);
		getContentPane().add(lblNewLabel_3);
		
		lblNewLabel_4 = new JLabel("Modelo");
		lblNewLabel_4.setBounds(10, 27, 77, 14);
		getContentPane().add(lblNewLabel_4);
		
		lblNewLabel_5 = new JLabel("Precio (S/.)");
		lblNewLabel_5.setBounds(10, 67, 77, 14);
		getContentPane().add(lblNewLabel_5);
		
		cboModelo = new JComboBox();
		cboModelo.setModel(new DefaultComboBoxModel(new String[] {"Mabe EMP6120PG0", "Indurama Parma", "Sole COSOL027", "Coldex CX602", "Reco Dakota"}));
		cboModelo.addItemListener(this);
		cboModelo.setBounds(98, 23, 181, 22);
		getContentPane().add(cboModelo);
		
		txtPrecio = new JTextField();
		txtPrecio.setBounds(97, 64, 182, 20);
		getContentPane().add(txtPrecio);
		txtPrecio.setColumns(10);
		
		txtAncho = new JTextField();
		txtAncho.setColumns(10);
		txtAncho.setBounds(97, 104, 182, 20);
		getContentPane().add(txtAncho);
		
		txtAlto = new JTextField();
		txtAlto.setColumns(10);
		txtAlto.setBounds(97, 144, 182, 20);
		getContentPane().add(txtAlto);
		
		txtFondo = new JTextField();
		txtFondo.setColumns(10);
		txtFondo.setBounds(97, 184, 182, 20);
		getContentPane().add(txtFondo);
		
		txtQuemadores = new JTextField();
		txtQuemadores.setColumns(10);
		txtQuemadores.setBounds(97, 224, 182, 20);
		getContentPane().add(txtQuemadores);
		
		btnCerrar = new JButton("Cerrar");
		btnCerrar.addActionListener(this);
		btnCerrar.setBounds(403, 27, 89, 23);
		getContentPane().add(btnCerrar);
		
		btnGrabar = new JButton("Grabar");
		btnGrabar.addActionListener(this);
		btnGrabar.setBounds(403, 67, 89, 23);
		getContentPane().add(btnGrabar);

		txtPrecio.setText(""+MainFrame.precio0);
		txtAncho.setText(""+MainFrame.ancho0);
		txtAlto.setText(""+MainFrame.alto0);
		txtFondo.setText(""+MainFrame.fondo0);
		txtQuemadores.setText(""+MainFrame.quemadores0);
	}
	public void itemStateChanged(ItemEvent e) {
		if (e.getSource() == cboModelo) {
			itemStateChangedCboModelo(e);
		}
	}
	protected void itemStateChangedCboModelo(ItemEvent e) {
		//declarando las variables 
		double precio, ancho, alto, fondo;
		int item, quemadores;
		//índice del jcomboBox
		item = cboModelo.getSelectedIndex(); 
		//asignando las variables de retorno
		precio = precio(item);
		ancho = ancho(item);
		alto = alto(item);
		fondo = fondo(item);
		quemadores = quemadores(item);
				
		mostrarResultado( precio, ancho, alto, fondo, quemadores);
		}
		double precio(int item) {
			switch (item) {
					case 0: return MainFrame.precio0;
					case 1: return MainFrame.precio1;
					case 2: return MainFrame.precio2;
					case 3: return MainFrame.precio3;
					default: return MainFrame.precio4;
					}		
				}
		double ancho(int item) {
			switch(item) {
					case 0: return MainFrame.ancho0;
					case 1: return MainFrame.ancho1;
					case 2: return MainFrame.ancho2;
					case 3: return MainFrame.ancho3;
					default: return MainFrame.ancho4;
					}
				}
		double alto(int item) {
			switch(item) {
					case 0: return MainFrame.alto0;
					case 1: return MainFrame.alto1;
					case 2: return MainFrame.alto2;
					case 3: return MainFrame.alto3;
					default: return MainFrame.alto4;
					}
				}
		double fondo(int item) {
			switch(item) {
					case 0: return MainFrame.fondo0;
					case 1: return MainFrame.fondo1;
					case 2: return MainFrame.fondo2;
					case 3: return MainFrame.fondo3;
					default: return MainFrame.fondo4;
					}
				}
		int quemadores(int item) {
			switch(item) {
					case 0: return MainFrame.quemadores0;
					case 1: return MainFrame.quemadores1;
					case 2: return MainFrame.quemadores2;
					case 3: return MainFrame.quemadores3;
					default: return MainFrame.quemadores4;
					}
				}
		//mostrando los resultados
		void mostrarResultado(double precio, double ancho, double alto, double fondo, int
						quemadores) {
			txtPrecio.setText(""+precio);
			txtAlto.setText(""+alto);
			txtAncho.setText(""+ancho);
			txtFondo.setText(""+fondo);
			txtQuemadores.setText(""+quemadores);
		}
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnCerrar) {
			actionPerformedBtnCerrar(e);
		}
		if (e.getSource() == btnGrabar) {
			actionPerformedBtnGrabar(e);
		}
	}
	protected void actionPerformedBtnGrabar(ActionEvent e) {
		//declarando las variable item del indice del combobox
		int item = cboModelo.getSelectedIndex();
		
		//Llamando metodos
		nuevoPrecio(item);
		nuevoAncho(item);
		nuevoAlto(item);
		nuevoFondo(item);
		nuevoQuemador(item);
		
		//Metodo para mostrar aviso de modificacion exitosa
		JOptionPane.showInternalMessageDialog(null, "Modificacion exitosa", "Aviso", 1, null);
		dispose();
	}
		void nuevoPrecio(int item) {
			//modificando el valor del precio según el modelo seleccionado
			switch(item) {
			case 0: MainFrame.precio0 = Double.parseDouble(txtPrecio.getText());
			break;
			case 1: MainFrame.precio1 = Double.parseDouble(txtPrecio.getText());
			break;
			case 2: MainFrame.precio2 = Double.parseDouble(txtPrecio.getText());
			break;
			case 3: MainFrame.precio3 = Double.parseDouble(txtPrecio.getText());
			break;
			default: MainFrame.precio4 = Double.parseDouble(txtPrecio.getText());
				}
			}
		void nuevoAncho(int item) {
			//modificando el valor del precio según el modelo seleccionado
			switch(item) {
			case 0: MainFrame.ancho0 = Double.parseDouble(txtAncho.getText());
			break;
			case 1: MainFrame.ancho1 = Double.parseDouble(txtAncho.getText());
			break;
			case 2: MainFrame.ancho2 = Double.parseDouble(txtAncho.getText());
			break;
			case 3: MainFrame.ancho3 = Double.parseDouble(txtAncho.getText());
			break;
			default: MainFrame.ancho4 = Double.parseDouble(txtAncho.getText());
				}
			}
		void nuevoAlto(int item) {
			//modificando el valor del precio según el modelo seleccionado
			switch(item) {
			case 0: MainFrame.alto0 = Double.parseDouble(txtAlto.getText());
			break;
			case 1: MainFrame.alto1 = Double.parseDouble(txtAlto.getText());
			break;
			case 2: MainFrame.alto2 = Double.parseDouble(txtAlto.getText());
			break;
			case 3: MainFrame.alto3 = Double.parseDouble(txtAlto.getText());
			break;
			default: MainFrame.alto4 = Double.parseDouble(txtAlto.getText());
				}
			}
		void nuevoFondo(int item) {
			//modificando el valor del precio según el modelo seleccionado
			switch(item) {
			case 0: MainFrame.fondo0 = Double.parseDouble(txtFondo.getText());
			break;
			case 1: MainFrame.fondo1 = Double.parseDouble(txtFondo.getText());
			break;
			case 2: MainFrame.fondo2 = Double.parseDouble(txtFondo.getText());
			break;
			case 3: MainFrame.fondo3 = Double.parseDouble(txtFondo.getText());
			break;
			default: MainFrame.fondo4 = Double.parseDouble(txtFondo.getText());
				}
			}
		void nuevoQuemador(int item) {
			//modificando el valor del precio según el modelo seleccionado
			switch(item) {
			case 0: MainFrame.quemadores0 = Integer.parseInt(txtQuemadores.getText());
			break;
			case 1: MainFrame.quemadores1 = Integer.parseInt(txtQuemadores.getText());
			break;
			case 2: MainFrame.quemadores2 = Integer.parseInt(txtQuemadores.getText());
			break;
			case 3: MainFrame.quemadores3 = Integer.parseInt(txtQuemadores.getText());
			break;
			default: MainFrame.quemadores4 = Integer.parseInt(txtQuemadores.getText());
				}
			}
	protected void actionPerformedBtnCerrar(ActionEvent e) {
		dispose();
	}
	}
	

