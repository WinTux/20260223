package com.wintux.j;

import java.io.IOException;
import java.net.URL;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ResourceBundle;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.wintux.j.Models.Estudiante;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class PrimaryController implements Initializable{
	@FXML
    private TableView<Estudiante> tabla;
    @FXML
	private TableColumn<Estudiante, Integer> colMatricula;
    @FXML
	private TableColumn<Estudiante, String> colNombre;
	
	@FXML
    private void switchToSecondary() throws IOException {
        App.setRoot("secondary");
    }

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		System.out.println("*** Conexión a la DDBB ***");
		  Transaction tx = null;
		  Session session = HibernateUtil.getSessionFactory().openSession();
		  System.out.println("*** obteniendo estudiante ***");
		  List<Estudiante> estudiantes = new LinkedList<Estudiante>();
		  try {
			  tx = session.beginTransaction();
			  String hql = "FROM Estudiante";
			  estudiantes = session.createQuery(hql, Estudiante.class).list();
			  tx.commit();
		  }catch(HibernateException e) {
			  e.printStackTrace();
			  if(tx!=null)
				  tx.rollback();
		  }finally {
			  session.close();
		  }
		  
		  for(Iterator iterador = estudiantes.iterator(); iterador.hasNext();) {
			  Estudiante e = (Estudiante) iterador.next();
			  System.out.println("Matricula: "+ e.getMatricula());
			  System.out.println("Apellido: "+ e.getApellido());
		  }
		  
		  
		  colMatricula.setCellValueFactory(new PropertyValueFactory<>("Matricula"));
		  colNombre.setCellValueFactory(new PropertyValueFactory<>("Nombre"));
		  ObservableList<Estudiante> listaEstudiantes;
		  listaEstudiantes = FXCollections.observableArrayList(estudiantes);
		  tabla.setItems(listaEstudiantes);
	}
}
