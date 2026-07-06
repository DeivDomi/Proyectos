package Proyecto_Final;

import java.awt.EventQueue;

import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import java.text.DecimalFormat;
import java.awt.event.ItemListener;
import java.awt.event.ItemEvent;
import javax.swing.DefaultComboBoxModel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class generar_reportes extends JInternalFrame implements ItemListener, ActionListener {

	private static final long serialVersionUID = 1L;
	private JLabel lblNewLabel;
	private JComboBox cboTipo_reporte;
	private JButton btnNewButton;
	private JTextArea textArea;
	private JScrollPane scrollPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					generar_reportes frame = new generar_reportes();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	//VARIABLE GLOBAL PARA JCOMBOBOX TIPO REPORTE
	//Variable que captura el indice del item selccionado en el 
	int item;
	//variables que guardan los valores de las variables globales Public Static de MainFrame:
	String modelo0 = MainFrame.modelo0, modelo1 = MainFrame.modelo1, modelo2 =
			MainFrame.modelo2, modelo3 = MainFrame.modelo3, modelo4 = MainFrame.modelo4;
	int cantVentas0 = MainFrame.contador_venta0, cantVentas1 = MainFrame.contador_venta1,
	cantVentas2 = MainFrame.contador_venta2, cantVentas3 = MainFrame.contador_venta3,
	cantVentas4 = MainFrame.contador_venta4;
	int unidVendidas0 = MainFrame.cantUni_vendidas0, unidVendidas1 =
			MainFrame.cantUni_vendidas1, unidVendidas2 = MainFrame.cantUni_vendidas2, unidVendidas3 =
					MainFrame.cantUni_vendidas3, unidVendidas4 = MainFrame.cantUni_vendidas4;
	double impAcum0 = MainFrame.importe_acumulado0, impAcum1 =
			MainFrame.importe_acumulado1, impAcum2 = MainFrame.importe_acumulado2, impAcum3 =
					MainFrame.importe_acumulado3, impAcum4 = MainFrame.importe_acumulado4;
	double porCuota0 = MainFrame.porcentaje_cuota0, porCuota1 =
			MainFrame.porcentaje_cuota1, porCuota2 = MainFrame.porcentaje_cuota2, porCuota3 =
					MainFrame.porcentaje_cuota3, porCuota4 = MainFrame.porcentaje_cuota4;
	int cantOptima = MainFrame.cantidadOptima;
	double precio0 = MainFrame.precio0, precio1 = MainFrame.precio1, precio2 =
			MainFrame.precio2, precio3 = MainFrame.precio3, precio4 = MainFrame.precio4;
	double ancho0 = MainFrame.ancho0, ancho1 = MainFrame.ancho1, ancho2 =
			MainFrame.ancho2, ancho3 = MainFrame.ancho3, ancho4 = MainFrame.ancho4;
	//Calculando variables globales precioPromedio y anchoPromedio
	double precioPromedio = (precio0 + precio1 + precio2 + precio3 + precio4)/5;
	double anchoPromedio = (ancho0 + ancho1 + ancho2 + ancho3 + ancho4)/5;
	//Creando el objeto formato1 tipo DecimalFormat que realizará el redondeo de los valores a 2 decimales
	DecimalFormat formato1 = new DecimalFormat("0.00");

	/**
	 * Create the frame.
	 */
	public generar_reportes() {
		setIconifiable(true);
		setClosable(true);
		setTitle("Generar reportes");
		setBounds(100, 100, 720, 349);
		getContentPane().setLayout(null);
		
		lblNewLabel = new JLabel("Tipo de reporte");
		lblNewLabel.setBounds(20, 27, 125, 14);
		getContentPane().add(lblNewLabel);
		
		cboTipo_reporte = new JComboBox();
		cboTipo_reporte.setModel(new DefaultComboBoxModel(new String[] {"Venta por modelo", "Venta en relacion a la venta optima", "Precios en relacion al precio promedio", "Promedios, menores y mayores"}));
		cboTipo_reporte.addItemListener(this);
		cboTipo_reporte.setBounds(127, 23, 372, 22);
		getContentPane().add(cboTipo_reporte);
		
		btnNewButton = new JButton("Cerrar");
		btnNewButton.addActionListener(this);
		btnNewButton.setBounds(577, 23, 89, 23);
		getContentPane().add(btnNewButton);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(20, 64, 663, 231);
		getContentPane().add(scrollPane);
		
		textArea = new JTextArea();
		scrollPane.setViewportView(textArea);
		
		//MOSTRANDO EL PRIMER REPORTE EN EL TXTAREA (REPORTE DEL ITEM 0 DEL JCOMBOBOX)
		reportePor_modelo();

	}

	public void itemStateChanged(ItemEvent e) {
		if (e.getSource() == cboTipo_reporte) {
			itemStateChangedCboTipo_reporte(e);
		}
	}
	protected void itemStateChangedCboTipo_reporte(ItemEvent e) {
		//Llamando al Metodo
		obtenerTipo_reporte();
	}
	//METODOS PARA EL JCOMBOBOX TIPO REPORTE
	void obtenerTipo_reporte() {
	//Capturando el indice del elemento seleccionado en el JcomboBox
	item = cboTipo_reporte.getSelectedIndex();
	//Obteniendo el reporte de acuerdo al item seleccionado
	switch(item) {
	case 0:
	//Llamando al Metodo
	reportePor_modelo();
	break;
	case 1:
	//Llamando al Metodo
	reporteVenta_optima();
	break;
	case 2:
	//Llamando al Metodo
	reportePrecio_promedio();
	break;
	default:
	//Llamando al Metodo
	reportePromedioMenoresMayores();
	}
	//colocando el cursor en la posicion 0 del JtextArea para que muestre la primera linea de los reportes
	textArea.setCaretPosition(0);
	}
	//METODO REPORTE VENTAS POR MODELO POR MODELO
	void reportePor_modelo() {
	//imprimir titulo del reporte generado
		textArea.setText("VENTAS POR MODELO \n\n");
	//imprimiendo listado del reporte por modelo
		textArea.append("Modelo : " + modelo0 + "\n");
		textArea.append("Cantidad de Ventas : " + cantVentas0 + "\n");
		textArea.append("Cantidad de Unidades Vendidas : " + unidVendidas0 + "\n");
		textArea.append("Importe total vendido : S/." + formato1.format(impAcum0) + "\n");
		textArea.append("Aporte a la cuota diaria : " + formato1.format(porCuota0) + "%" + "\n\n");
		textArea.append("Modelo : " + modelo1 + "\n");
		textArea.append("Cantidad de Ventas : " + cantVentas1 + "\n");
		textArea.append("Cantidad de Unidades Vendidas : " + unidVendidas1 + "\n");
		textArea.append("Importe total vendido : S/." + formato1.format(impAcum1) + "\n");
		textArea.append("Aporte a la cuota diaria : " + formato1.format(porCuota1) + "%" + "\n\n");
		textArea.append("Modelo : " + modelo2 + "\n");
		textArea.append("Cantidad de Ventas : " + cantVentas2 + "\n");
		textArea.append("Cantidad de Unidades Vendidas : " + unidVendidas2 + "\n");
		textArea.append("Importe total vendido : S/." + formato1.format(impAcum2) + "\n");
		textArea.append("Aporte a la cuota diaria : " + formato1.format(porCuota2) + "%" + "\n\n");
		textArea.append("Modelo : " + modelo3 + "\n");
		textArea.append("Cantidad de Ventas : " + cantVentas3 + "\n");
		textArea.append("Cantidad de Unidades Vendidas : " + unidVendidas3 + "\n");
		textArea.append("Importe total vendido : S/." + formato1.format(impAcum3) + "\n");
		textArea.append("Aporte a la cuota diaria : " + formato1.format(porCuota3) + "%" + "\n\n");
		textArea.append("Modelo : " + modelo4 + "\n");
		textArea.append("Cantidad de Ventas : " + cantVentas4 + "\n");
		textArea.append("Cantidad de Unidades Vendidas : " + unidVendidas4 + "\n");
		textArea.append("Importe total vendido : S/." + formato1.format(impAcum4) + "\n");
		textArea.append("Aporte a la cuota diaria : " + formato1.format(porCuota4) + "%" + "\n\n");
	//colocando el cursor en la posicion 0 del JtextArea para que muestre la primera linea del reporte
		textArea.setCaretPosition(0);
	}
	//METODO REPORTE VENTAS EN RELACION A LA VENTA ÓPTIMA
	void reporteVenta_optima() {
	//imprimir titulo del reporte generado
		textArea.setText("VENTAS EN RELACIÓN A LA VENTA ÓPTIMA" + "\n\n");
	//Imprimiendo el listado por modelo
	//Modelo0
		textArea.append("Modelo : " + modelo0 + "\n");
		if (unidVendidas0 < cantOptima)textArea.append("Cantidad de unidades vendidas : " + 
				unidVendidas0 + "(" + (cantOptima - unidVendidas0) + " menos que la cantidad óptima)" + "\n\n");
		else if(unidVendidas0 > cantOptima)
			textArea.append("Cantidad de unidades vendidas : " + unidVendidas0 + "(" + 
					(unidVendidas0 - cantOptima) + " más que la cantidad óptima)" + "\n\n");
		else
			textArea.append("Cantidad de unidades vendidas : " + unidVendidas0 + 
					"(igual a la cantidad óptima)" + "\n\n");
		//Modelo1
		textArea.append("Modelo : " + modelo1 + "\n");
		if (unidVendidas1 < cantOptima)
			textArea.append("Cantidad de unidades vendidas : " + unidVendidas1 + "(" +
					(cantOptima - unidVendidas1) + " menos que la cantidad óptima)" + "\n\n");
		else if(unidVendidas1 > cantOptima)
			textArea.append("Cantidad de unidades vendidas : " + unidVendidas1 + "(" +
					(unidVendidas1 - cantOptima) + " más que la cantidad óptima)" + "\n\n");
		else
			textArea.append("Cantidad de unidades vendidas : " + unidVendidas1 + 
					"(igual a la cantidad óptima)" + "\n\n");
		//Modelo2
		textArea.append("Modelo : " + modelo2 + "\n");
		if (unidVendidas2 < cantOptima)
			textArea.append("Cantidad de unidades vendidas : " + unidVendidas2 + "(" +
					(cantOptima - unidVendidas2) + " menos que la cantidad óptima)" + "\n\n");
		else if(unidVendidas2 > cantOptima)
			textArea.append("Cantidad de unidades vendidas : " + unidVendidas2 + "(" +
					(unidVendidas2 - cantOptima) + " más que la cantidad óptima)" + "\n\n");
		else
			textArea.append("Cantidad de unidades vendidas : " + unidVendidas2 + 
					"(igual a la cantidad óptima)" + "\n\n");
		//Modelo3
		textArea.append("Modelo : " + modelo3 + "\n");
		if (unidVendidas3 < cantOptima)
			textArea.append("Cantidad de unidades vendidas : " + unidVendidas3 + "(" + 
					(cantOptima - unidVendidas3) + " menos que la cantidad óptima)" + "\n\n");
		else if(unidVendidas3 > cantOptima)
			textArea.append("Cantidad de unidades vendidas : " + unidVendidas3 + "(" +
					(unidVendidas3 - cantOptima) + " más que la cantidad óptima)" + "\n\n");
		else
			textArea.append("Cantidad de unidades vendidas : " + unidVendidas3 + 
					"(igual a la cantidad óptima)" + "\n\n");
		//Modelo4
		textArea.append("Modelo : " + modelo4 + "\n");
		if (unidVendidas4 < cantOptima)
			textArea.append("Cantidad de unidades vendidas : " + unidVendidas4 + "(" +
					(cantOptima - unidVendidas4) + " menos que la cantidad óptima)" + "\n\n");
		else if(unidVendidas4 > cantOptima)
			textArea.append("Cantidad de unidades vendidas : " + unidVendidas4 + "(" +
					(unidVendidas4 - cantOptima) + " más que la cantidad óptima)" + "\n\n");
		else
			textArea.append("Cantidad de unidades vendidas : " + unidVendidas4 + 
					"(igual a la cantidad óptima)" + "\n\n");
			}
	//METODO REPORTE EN RELACION AL PRECIO PROMEDIO
	void reportePrecio_promedio() {
	//imprimir titulo del reporte 
		textArea.setText("PRECIO EN RELACIÓN AL PRECIO PROMEDIO" + "\n\n");
	//Imprimiendo el listado por modelo
	//Modelo0
		textArea.append("Modelo : " + modelo0 + "\n");
		if (precio0 < precioPromedio)
			textArea.append("Precio : S/. " + precio0 + "(Menor al Promedio)\n\n");
		else if(precio0 > precioPromedio)
			textArea.append("Precio : S/. " + precio0 + "(Mayor al Promedio)\n\n");
		else
			textArea.append("Precio : S/. " + precio0 + "(Igual al Promedio)\n\n");
	//Modelo1
		textArea.append("Modelo : " + modelo1 + "\n");
		if (precio1 < precioPromedio)
			textArea.append("Precio : S/. " + precio1 + "(Menor al Promedio)\n\n");
		else if(precio1 > precioPromedio)
			textArea.append("Precio : S/. " + precio1 + "(Mayor al Promedio)\n\n");
		else
			textArea.append("Precio : S/. " + precio1 + "(Igual al Promedio)\n\n");
		//Modelo2
		textArea.append("Modelo : " + modelo2 + "\n");
		if (precio2 < precioPromedio)
			textArea.append("Precio : S/. " + precio2 + "(Menor al Promedio)\n\n");
		else if(precio2 > precioPromedio)
			textArea.append("Precio : S/. " + precio2 + "(Mayor al Promedio)\n\n");
		else
			textArea.append("Precio : S/. " + precio2 + "(Igual al Promedio)\n\n");
		//Modelo3
		textArea.append("Modelo : " + modelo3 + "\n");
		if (precio3 < precioPromedio)
			textArea.append("Precio : S/. " + precio3 + "(Menor al Promedio)\n\n");
		else if(precio3 > precioPromedio)
			textArea.append("Precio : S/. " + precio3 + "(Mayor al Promedio)\n\n");
		else
			textArea.append("Precio : S/. " + precio3 + "(Igual al Promedio)\n\n");
		//Modelo4
		textArea.append("Modelo : " + modelo4 + "\n");
		if (precio4 < precioPromedio)
			textArea.append("Precio : S/. " + precio4 + "(Menor al Promedio)\n\n");
		else if(precio4 > precioPromedio)
			textArea.append("Precio : S/. " + precio4 + "(Mayor al Promedio)\n\n");
		else
			textArea.append("Precio : S/. " + precio4 + "(Igual al Promedio)\n\n");
	}
	//METODO REPORTE PROMEDIOS, MENORES Y MAYORES
	void reportePromedioMenoresMayores() {
	//imprimir titulo del reporte generado
		textArea.setText("PROMEDIOS, MENORES Y MAYORES" + "\n\n");
		textArea.append("Precio Promedio : S/. " + formato1.format(precioPromedio) + "\n");
		//hallando e imprimiendo el precio menor
		if (precio0 <= precio1 && precio0 <= precio2 && precio0 <= precio3 && precio0 <=
		precio4)
			textArea.append("Precio menor : S/. " + precio0 + "\n");
		else if (precio1 <= precio0 && precio1 <= precio2 && precio1 <= precio3 &&
		precio1 <= precio4)
			textArea.append("Precio menor : S/. " + precio1 + "\n");
		else if (precio2 <= precio0 && precio2 <= precio1 && precio2 <= precio3 &&
		precio2 <= precio4)
			textArea.append("Precio menor : S/. " + precio2 + "\n");
		else if (precio3 <= precio0 && precio3 <= precio2 && precio3 <= precio1 &&
		precio3 <= precio4)
			textArea.append("Precio menor : S/. " + precio3 + "\n");
		else
			textArea.append("Precio menor : S/. " + precio4 + "\n");
		//hallando e imprimiendo el precio mayor
		if (precio0 >= precio1 && precio0 >= precio2 && precio0 >= precio3 && precio0 >=
		precio4)
			textArea.append("Precio mayor : S/. " + precio0 + "\n\n");
		else if (precio1 >= precio0 && precio1 >= precio2 && precio1 >= precio3 &&
		precio1 >= precio4)
			textArea.append("Precio mayor : S/. " + precio1 + "\n\n");
		else if (precio2 >= precio0 && precio2 >= precio1 && precio2 >= precio3 &&
		precio2 >= precio4)
			textArea.append("Precio mayor : S/. " + precio2 + "\n\n");
		else if (precio3 >= precio0 && precio3 >= precio2 && precio3 >= precio1 &&
		precio3 >= precio4)
			textArea.append("Precio mayor : S/. " + precio3 + "\n\n");
		else
			textArea.append("Precio mayor : S/. " + precio4 + "\n\n");
			//imprimiendo ancho promedio
			textArea.append("Ancho promedio : " + anchoPromedio + " cm\n");
		//hallando e imprimiendo el ancho menor
		if (ancho0 <= ancho1 && ancho0 <= ancho2 && ancho0 <= ancho3 && ancho0 <= ancho4)
			textArea.append("Ancho menor : " + ancho0 + " cm\n");
		else if (ancho1 <= ancho0 && ancho1 <= ancho2 && ancho1 <= ancho3 && ancho1 <= ancho4)
			textArea.append("Ancho menor : " + ancho1 + " cm\n");
		else if (ancho2 <= ancho0 && ancho2 <= ancho1 && ancho2 <= ancho3 && ancho2 <= ancho4)
			textArea.append("Ancho menor : " + ancho2 + " cm\n");
		else if (ancho3 <= ancho0 && ancho3 <= ancho2 && ancho3 <= ancho1 && ancho3 <= ancho4)
			textArea.append("Ancho menor : " + ancho3 + " cm\n");
		else
			textArea.append("Ancho menor : " + ancho4 + " cm\n");
		//hallando e imprimiendo el ancho mayor
		if (ancho0 >= ancho1 && ancho0 >= ancho2 && ancho0 >= ancho3 && ancho0 >= ancho4)
			textArea.append("Ancho mayor : " + ancho0 + " cm");
		else if (ancho1 >= ancho0 && ancho1 >= ancho2 && ancho1 >= ancho3 && ancho1 >= ancho4)
			textArea.append("Ancho mayor : " + ancho1 + " cm");
		else if (ancho2 >= ancho0 && ancho2 >= ancho1 && ancho2 >= ancho3 && ancho2 >= ancho4)
			textArea.append("Ancho mayor : " + ancho2 + " cm");
		else if (ancho3 >= ancho0 && ancho3 >= ancho2 && ancho3 >= ancho1 && ancho3 >= ancho4)
			textArea.append("Ancho mayor : " + ancho3 + " cm");
		else
			textArea.append("Ancho mayor : " + ancho4 + " cm");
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
	
	
