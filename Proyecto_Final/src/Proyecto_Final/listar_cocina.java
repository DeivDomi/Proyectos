package Proyecto_Final;

import java.awt.EventQueue;

import javax.swing.JInternalFrame;
import javax.swing.JTextArea;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.ScrollPaneConstants;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class listar_cocina extends JInternalFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JButton btnNewButton;
	private JButton btnNewButton_1;
	private JScrollPane scrollPane;
	private JTextArea txtListado;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					listar_cocina frame = new listar_cocina();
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
	public listar_cocina() {
		setIconifiable(true);
		setClosable(true);
		setTitle("Listado de cocinas");
		setBounds(100, 100, 584, 409);
		getContentPane().setLayout(null);
		
		btnNewButton = new JButton("Cerrar");
		btnNewButton.addActionListener(this);
		btnNewButton.setBounds(180, 324, 89, 23);
		getContentPane().add(btnNewButton);
		
		btnNewButton_1 = new JButton("Listar");
		btnNewButton_1.addActionListener(this);
		btnNewButton_1.setBounds(296, 324, 89, 23);
		getContentPane().add(btnNewButton_1);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(24, 30, 515, 265);
		getContentPane().add(scrollPane);
		
		txtListado = new JTextArea();
		txtListado.setEditable(false);
		scrollPane.setViewportView(txtListado);

	}
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnNewButton) {
			actionPerformedBtnNewButton(e);
		}
		if (e.getSource() == btnNewButton_1) {
			actionPerformedBtnNewButton_1(e);
		}
	}
	protected void actionPerformedBtnNewButton_1(ActionEvent e) {
	txtListado.setText("LISTADO DE COCINAS\n\n");
	
	//LLAMANDO A LOS METODOS QUE LISTAN LOS MODELOS
	listadoModelo0();
	listadoModelo1();
	listadoModelo2();
	listadoModelo3();
	listadoModelo4();
	
	//COLOCANDO EL CURSOR EN LA PRIMERA POSICION DEL JTEXTAREA
	txtListado.setCaretPosition(0);
	}
	//METODOS PARA LISTAR POR MODELO
	void listadoModelo0() {
	txtListado.append("Modelo 		: "+ MainFrame.modelo0 + "\n");
	txtListado.append("Precio 		: "+"S/. "+MainFrame.precio0 + "\n");
	txtListado.append("Profundidad		: "+ MainFrame.fondo0 +" cm"+"\n");
	txtListado.append("Ancho 		: "+ MainFrame.ancho0 +" cm"+"\n");
	txtListado.append("Alto 		: "+ MainFrame.alto0 +" cm"+"\n");
	txtListado.append("Quemadores		: "+ MainFrame.quemadores0 + "\n\n");
	}
	void listadoModelo1() {
	txtListado.append("Modelo 		: "+ MainFrame.modelo1 + "\n");
	txtListado.append("Precio 		: "+"S/. "+MainFrame.precio1 + "\n");
	txtListado.append("Profundidad 		: "+ MainFrame.fondo1 +" cm"+"\n");
	txtListado.append("Ancho 		: "+ MainFrame.ancho1 +" cm"+"\n");
	txtListado.append("Alto 		: "+ MainFrame.alto1 +" cm"+"\n");
	txtListado.append("Quemadores 		: "+ MainFrame.quemadores1 + "\n\n");
	}
	void listadoModelo2() {
	txtListado.append("Modelo 		: "+ MainFrame.modelo2 + "\n");
	txtListado.append("Precio 		: "+"S/. "+MainFrame.precio2 + "\n");
	txtListado.append("Profundidad 		: "+ MainFrame.fondo2 +" cm"+"\n");
	txtListado.append("Ancho 		: "+ MainFrame.ancho2 +" cm"+"\n");
	txtListado.append("Alto 		: "+ MainFrame.alto2 +" cm"+"\n");
	txtListado.append("Quemadores 		: "+ MainFrame.quemadores2 + "\n\n");
	}
	void listadoModelo3() {
	txtListado.append("Modelo 		: "+ MainFrame.modelo3 + "\n");
	txtListado.append("Precio 		: "+"S/. "+MainFrame.precio3 + "\n");
	txtListado.append("Profundidad 		: "+ MainFrame.fondo3 +" cm"+"\n");
	txtListado.append("Ancho 		: "+ MainFrame.ancho3 +" cm"+"\n");
	txtListado.append("Alto 		: "+ MainFrame.alto3 +" cm"+"\n");
	txtListado.append("Quemadores 		: "+ MainFrame.quemadores3 + "\n\n");
	}
	void listadoModelo4() {
	txtListado.append("Modelo 		: "+ MainFrame.modelo4 + "\n");
	txtListado.append("Precio 		: "+"S/. "+MainFrame.precio4 + "\n");
	txtListado.append("Profundidad 		: "+ MainFrame.fondo4 +" cm"+"\n");
	txtListado.append("Ancho 		: "+ MainFrame.ancho4 +" cm"+"\n");
	txtListado.append("Alto 		: "+ MainFrame.alto4 +" cm"+"\n");
	txtListado.append("Quemadores 		: "+ MainFrame.quemadores4 + "\n\n");
	};
	
	protected void actionPerformedBtnNewButton(ActionEvent e) {
		dispose();
	}
}
