package Proyecto_Final;

import java.awt.EventQueue;

import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.JTextArea;
import javax.swing.JButton;
import javax.swing.DefaultComboBoxModel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.ItemListener;
import java.awt.event.ItemEvent;

public class consultar_cocina extends JInternalFrame implements ItemListener, ActionListener  {

	private static final long serialVersionUID = 1L;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	private JLabel lblNewLabel_2;
	private JLabel lblNewLabel_3;
	private JLabel lblNewLabel_4;
	private JLabel lblNewLabel_5;
	private JComboBox<String> cboModelo;
	private JTextArea txtPrecio;
	private JTextArea txtAncho;
	private JTextArea txtAlto;
	private JTextArea txtFondo;
	private JTextArea txtQuemadores;
	private JButton btnNewButton;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					consultar_cocina frame = new consultar_cocina();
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
	public consultar_cocina() {
		setIconifiable(true);
		setClosable(true);
		setTitle("Consultar cocina");
		setBounds(100, 100, 530, 299);
		getContentPane().setLayout(null);
		
		lblNewLabel = new JLabel("Modelo");
		lblNewLabel.setBounds(10, 30, 77, 14);
		getContentPane().add(lblNewLabel);
		
		lblNewLabel_1 = new JLabel("Precio (S/.)");
		lblNewLabel_1.setBounds(10, 70, 77, 14);
		getContentPane().add(lblNewLabel_1);
		
		lblNewLabel_2 = new JLabel("Ancho (cm)");
		lblNewLabel_2.setBounds(10, 110, 77, 14);
		getContentPane().add(lblNewLabel_2);
		
		lblNewLabel_3 = new JLabel("Alto (cm)");
		lblNewLabel_3.setBounds(10, 150, 77, 14);
		getContentPane().add(lblNewLabel_3);
		
		lblNewLabel_4 = new JLabel("Fondo (cm)");
		lblNewLabel_4.setBounds(10, 190, 77, 14);
		getContentPane().add(lblNewLabel_4);
		
		lblNewLabel_5 = new JLabel("Quemadores");
		lblNewLabel_5.setBounds(10, 230, 77, 14);
		getContentPane().add(lblNewLabel_5);
		
		cboModelo = new JComboBox();
		cboModelo.addItemListener(this);
		cboModelo.setModel(new DefaultComboBoxModel(new String[] {"Mabe EMP6120PG0", "Indurama Parma", "Sole COSOL027", "Coldex CX602", "Reco Dakota"}));
		cboModelo.setBounds(98, 23, 181, 22);
		getContentPane().add(cboModelo);
		
		txtPrecio = new JTextArea();
		txtPrecio.setEditable(false);
		txtPrecio.setBounds(97, 62, 182, 22);
		getContentPane().add(txtPrecio);
		
		txtAncho = new JTextArea();
		txtAncho.setEditable(false);
		txtAncho.setBounds(97, 102, 182, 22);
		getContentPane().add(txtAncho);
		
		txtAlto = new JTextArea();
		txtAlto.setEditable(false);
		txtAlto.setBounds(97, 142, 182, 22);
		getContentPane().add(txtAlto);
		
		txtFondo = new JTextArea();
		txtFondo.setEditable(false);
		txtFondo.setBounds(97, 182, 182, 22);
		getContentPane().add(txtFondo);
		
		txtQuemadores = new JTextArea();
		txtQuemadores.setEditable(false);
		txtQuemadores.setBounds(97, 222, 182, 22);
		getContentPane().add(txtQuemadores);
		
		btnNewButton = new JButton("Cerrar");
		btnNewButton.addActionListener(this);
		btnNewButton.setBounds(387, 26, 89, 23);
		getContentPane().add(btnNewButton);
		
		//cargar los valores de las variables en los texfield al iniciar el jdialog
		txtPrecio.setText(""+MainFrame.precio0);
		txtAncho.setText(""+MainFrame.ancho0);
		txtAlto.setText(""+MainFrame.alto0);
		txtFondo.setText(""+MainFrame.fondo0);
		txtQuemadores.setText(""+MainFrame.quemadores0);
	}

	public void itemStateChanged(ItemEvent e) {
		if (e.getSource() == cboModelo) {
			itemStateChangedComboBox(e);
		}
	}
	protected void itemStateChangedComboBox(ItemEvent e) {
		//declarar las variables que se usarán para mostrar los resultados en el txtArea
		double precio, ancho, alto, fondo;
		int item, quemadores;
		//índice del comboBox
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
	    if (item == 0) {
	        return MainFrame.precio0;
	    } else if (item == 1) {
	        return MainFrame.precio1;
	    } else if (item == 2) {
	        return MainFrame.precio2;
	    } else if (item == 3) {
	        return MainFrame.precio3;
	    } else {
	        return MainFrame.precio4;
	    }
	}

	double ancho(int item) {
	    if (item == 0) {
	        return MainFrame.ancho0;
	    } else if (item == 1) {
	        return MainFrame.ancho1;
	    } else if (item == 2) {
	        return MainFrame.ancho2;
	    } else if (item == 3) {
	        return MainFrame.ancho3;
	    } else {
	        return MainFrame.ancho4;
	    }
	}
 
	double alto(int item) {
	    if (item == 0) {
	        return MainFrame.alto0;
	    } else if (item == 1) {
	        return MainFrame.alto1;
	    } else if (item == 2) {
	        return MainFrame.alto2;
	    } else if (item == 3) {
	        return MainFrame.alto3;
	    } else {
	        return MainFrame.alto4;
	    }
	}

	double fondo(int item) {
	    if (item == 0) {
	        return MainFrame.fondo0;
	    } else if (item == 1) {
	        return MainFrame.fondo1;
	    } else if (item == 2) {
	        return MainFrame.fondo2;
	    } else if (item == 3) {
	        return MainFrame.fondo3;
	    } else {
	        return MainFrame.fondo4;
	    }
	}

	int quemadores(int item) {
	    if (item == 0) {
	        return MainFrame.quemadores0;
	    } else if (item == 1) {
	        return MainFrame.quemadores1;
	    } else if (item == 2) {
	        return MainFrame.quemadores2;
	    } else if (item == 3) {
	        return MainFrame.quemadores3;
	    } else {
	        return MainFrame.quemadores4;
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
		if (e.getSource() == btnNewButton) {
			actionPerformedBtnNewButton(e);
		}
	}
	protected void actionPerformedBtnNewButton(ActionEvent e) {
		dispose();
	}
	}
