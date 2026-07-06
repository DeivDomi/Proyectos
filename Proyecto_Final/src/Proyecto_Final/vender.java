package Proyecto_Final;

import java.awt.EventQueue;

import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JTextArea;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JScrollPane;
import java.awt.event.ItemListener;
import java.text.DecimalFormat;
import java.awt.event.ItemEvent;
import javax.swing.JOptionPane;
import javax.swing.DefaultComboBoxModel;

public class vender extends JInternalFrame implements ActionListener, ItemListener {

	private static final long serialVersionUID = 1L;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	private JLabel lblNewLabel_2;
	private JComboBox cboModelo;
	private JTextField txtPrecio;
	private JTextField txtCantidad;
	private JButton btnVender;
	private JButton btnCerrar;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					vender frame = new vender();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	double precio_venta, imp_compra, imp_descuento, imp_pagar;
	int cantidad_venta;
	String obsequio;
	private JScrollPane scrollPane;
	private JTextArea txtS;

	/**
	 * Create the frame.
	 */
	public vender() {
		setIconifiable(true);
		setClosable(true);
		setTitle("Vender");
		setBounds(100, 100, 688, 393);
		getContentPane().setLayout(null);
		
		lblNewLabel = new JLabel("Modelo");
		lblNewLabel.setBounds(21, 39, 75, 14);
		getContentPane().add(lblNewLabel);
		
		lblNewLabel_1 = new JLabel("Precio (S/.)");
		lblNewLabel_1.setBounds(21, 79, 75, 14);
		getContentPane().add(lblNewLabel_1);
		
		lblNewLabel_2 = new JLabel("Cantidad");
		lblNewLabel_2.setBounds(21, 120, 75, 14);
		getContentPane().add(lblNewLabel_2);
		
		cboModelo = new JComboBox();
		cboModelo.setModel(new DefaultComboBoxModel(new String[] {"Mabe EMP6120PG0", "Indurama Parma", "Sole COSOL027", "Coldex CX602", "Reco Dakota"}));
		cboModelo.addItemListener(this);
		cboModelo.setBounds(118, 35, 147, 22);
		getContentPane().add(cboModelo);
		
		txtPrecio = new JTextField();
		txtPrecio.setBounds(118, 76, 147, 20);
		getContentPane().add(txtPrecio);
		txtPrecio.setColumns(10);
		
		txtCantidad = new JTextField();
		txtCantidad.setBounds(118, 117, 147, 20);
		getContentPane().add(txtCantidad);
		txtCantidad.setColumns(10);
		
		btnVender = new JButton("Vender");
		btnVender.addActionListener(this);
		btnVender.setBounds(544, 35, 89, 23);
		getContentPane().add(btnVender);
		
		btnCerrar = new JButton("Cerrar");
		btnCerrar.addActionListener(this);
		btnCerrar.setBounds(544, 75, 89, 23);
		getContentPane().add(btnCerrar);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(21, 173, 626, 179);
		getContentPane().add(scrollPane);
		
		txtS = new JTextArea();
		scrollPane.setViewportView(txtS);
		
		//cargando el precio al inciar el jdialog
		txtPrecio.setText(""+MainFrame.precio0);

	}
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnVender) {
			actionPerformedBtnVender(e);
		}
		if (e.getSource() == btnCerrar) {
			actionPerformedBtnNewButton_1(e);
		}
	}
	protected void actionPerformedBtnNewButton_1(ActionEvent e) {
		dispose();
	}
	public void itemStateChanged(ItemEvent e) {
		if (e.getSource() == cboModelo) {
			itemStateChangedCboModelo(e);
		}
	}
	protected void itemStateChangedCboModelo(ItemEvent e) {
		//cargando el valor del precio de acuerdo al comboBox modelo
		int item = cboModelo.getSelectedIndex();
		txtPrecio.setText("" + precio(item));
	}
	//METODO PARA TRAER EL PRECIO AL ELEGIR UN ITEM DEL JCOMBOBOX
	double precio(int item) {
	switch(item) {
	case 0: return MainFrame.precio0;
	case 1: return MainFrame.precio1;
	case 2: return MainFrame.precio2;
	case 3: return MainFrame.precio3;
	default: return MainFrame.precio4;
	}
	}
	
	protected void actionPerformedBtnVender(ActionEvent e) {
		//Llamando a los métodos
		obtenerDatos();
		importeCompra();
		importeDescuento();
		importePagar();
		obtenerObsequio();
		mostrarResultados();
		contAcum();
		contAcumTotal();
		mostrarMensajePantalla();
	}
	//METODOS PARA CALCULAR LAS VENTAS AL PRESIONAR EL BOTON VENDER
	//Metodo para obtener los valores de las JtextField
	void obtenerDatos() {
	precio_venta = Double.parseDouble(txtPrecio.getText());
	cantidad_venta = Integer.parseInt(txtCantidad.getText());
	}
	//Metodo Calcular importe de compra
	void importeCompra() {
	imp_compra = precio_venta * cantidad_venta;
	}
	//Metodo para calclar importe de descuento
	void importeDescuento() {
		if (cantidad_venta >= 16)
			imp_descuento = imp_compra * MainFrame.porcentaje4/100;
		else if(cantidad_venta >= 11)
			imp_descuento = imp_compra * MainFrame.porcentaje3/100;
		else if(cantidad_venta >= 6)
			imp_descuento = imp_compra * MainFrame.porcentaje2/100;
		else
			imp_descuento = imp_compra * MainFrame.porcentaje1/100;
	}
	//Metodo apra calcular importe a Pagar
	void importePagar() {
		imp_pagar = imp_compra - imp_descuento;
	}
	//Metodo para determinar el tipo de obsequio
	void obtenerObsequio() {
		if (cantidad_venta >= 6)
			obsequio = MainFrame.obsequio3;
		else if (cantidad_venta >= 2)
			obsequio = MainFrame.obsequio2;
		else
			obsequio = MainFrame.obsequio1;
	}
	//Metodo para mostrar los resultados en el JtextArea
	void mostrarResultados() {
		//Creando el objeto formato1 tipo DecimalFormat que realizará el redondeo de los valores a 2 decimales
		DecimalFormat redond = new DecimalFormat("0.00");
		//Mostrando el resultado de la venta en el txtArea
		txtS.setText("");
		txtS.append("BOLETA DE VENTA" + "\n\n");
		txtS.append("Modelo 			: " + cboModelo.getSelectedItem() + "\n");
		txtS.append("Precio 			: S/. " + redond.format(precio_venta) + "\n");
		txtS.append("Cantidad 			: " + cantidad_venta + "\n");
		txtS.append("Importe compra 		: S/. " + redond.format(imp_compra) + "\n");
		txtS.append("Importe descuento 		: S/. " + redond.format(imp_descuento) + "\n");
		txtS.append("Importe pagar 		     : S/. " + redond.format(imp_pagar) + "\n");
		txtS.append("Obsequio 			: " + obsequio);
	}
	//METODO CALCULAR LOS CONTAODORES Y ACUMULADORES POR MODELO
	void contAcum() {
		//Obteniendo el indice del elemento seleccionado
		int item = cboModelo.getSelectedIndex();
		//Calulando los:
		// - contadores de cantidad de ventas y unidades vendidas por modelo
		// - acumuladores de importes pagados por modelo
		// - porcentajes de cuota diarai por modelo
		//Estos valores servirán para poder generar los reportes
		switch(item) {
			case 0:
				MainFrame.contador_venta0 ++;
				MainFrame.importe_acumulado0 +=imp_pagar;
				MainFrame.porcentaje_cuota0 =
				(MainFrame.importe_acumulado0/MainFrame.cuotaDiaria)*100;
				MainFrame.cantUni_vendidas0 += cantidad_venta;
				break;
			case 1:
				MainFrame.contador_venta1 ++;
				MainFrame.importe_acumulado1 +=imp_pagar;
				MainFrame.porcentaje_cuota1 =
				(MainFrame.importe_acumulado1/MainFrame.cuotaDiaria)*100;
				MainFrame.cantUni_vendidas1 += cantidad_venta;
				break;
			case 2:
				MainFrame.contador_venta2 ++;
				MainFrame.importe_acumulado2 +=imp_pagar;
				MainFrame.porcentaje_cuota2 =
				(MainFrame.importe_acumulado2/MainFrame.cuotaDiaria)*100;
				MainFrame.cantUni_vendidas2 += cantidad_venta;
				break;
			case 3:
				MainFrame.contador_venta3 ++;
				MainFrame.importe_acumulado3 +=imp_pagar;
				MainFrame.porcentaje_cuota3 =
				(MainFrame.importe_acumulado3/MainFrame.cuotaDiaria)*100;
				MainFrame.cantUni_vendidas3 += cantidad_venta;
				break;
			default:
				MainFrame.contador_venta4 ++;
				MainFrame.importe_acumulado4 +=imp_pagar;
				MainFrame.porcentaje_cuota4 =
				(MainFrame.importe_acumulado4/MainFrame.cuotaDiaria)*100;
				MainFrame.cantUni_vendidas4 += cantidad_venta;
				}
		}
	//METODO CALCULAR LOS CONTADORES Y ACUMULADORES TOTALES
	//Se usarán para mostrar el aviso cada 5 ventas
	void contAcumTotal() {
		MainFrame.contador_ventaTotal ++;
		MainFrame.importe_acumuladoTotal+= imp_pagar;
		MainFrame.porcentaje_cuotaTotal += (imp_pagar/MainFrame.cuotaDiaria)*100;
	}
	//METODO PARA MOSTRAR MENSAJE EN PANTALLA CADA 5 VENTAS
	void mostrarMensajePantalla() {
		//verificacion si la cantidad de ventas acumuladas es multiplo de 5
		if (MainFrame.contador_ventaTotal % 5 == 0) {
		JOptionPane.showInternalMessageDialog(null, "Venta Nro. " +
		MainFrame.contador_ventaTotal + "\n" + "Importe total general acumulado: S/." +
		Math.round(MainFrame.importe_acumuladoTotal*100.0)/100.0 + "\n" + "Porcentaje de la cuota diaria: " 
			+ Math.round(MainFrame.porcentaje_cuotaTotal*100.0)/100.0 + "%", "Avance de Ventas" , 1, null);
		}
		}
	}
	
