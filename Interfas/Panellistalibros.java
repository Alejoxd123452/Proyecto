package Interfas;

import World.Libro;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class Panellistalibros extends JPanel
{
    private JTable tabla;
    private DefaultTableModel modelo;

    public Panellistalibros( )
    {
        setBorder( new TitledBorder( "Libros" ) );
        setLayout( new BorderLayout( ) );

        String[] columnas = { "Código", "Título", "Estado", "Calificación" };
        modelo = new DefaultTableModel( columnas, 0 )
        {
            @Override
            public boolean isCellEditable( int fila, int columna ) { return false; }
        };

        tabla = new JTable( modelo );
        tabla.setSelectionMode( ListSelectionModel.SINGLE_SELECTION );
        tabla.setRowHeight( 22 );

        add( new JScrollPane( tabla ), BorderLayout.CENTER );
    }

    public void actualizar( List<Libro> libros )
    {
        modelo.setRowCount( 0 );
        for( Libro libro : libros )
        {
            String estado = libro.estaPrestado( ) ? "Prestado" : "Disponible";
            modelo.addRow( new Object[]{
                    libro.darCodigo( ), libro.darTitulo( ), estado, libro.darCalificacion( )
            } );
        }
    }

    /** Devuelve el código del libro seleccionado en la tabla, o null si no hay selección. */
    public String darCodigoSeleccionado( )
    {
        int fila = tabla.getSelectedRow( );
        if( fila == -1 ) return null;
        return (String) modelo.getValueAt( fila, 0 );
    }

    public void agregarListenerSeleccion( ListSelectionListener listener )
    {
        tabla.getSelectionModel( ).addListSelectionListener( listener );
    }
}