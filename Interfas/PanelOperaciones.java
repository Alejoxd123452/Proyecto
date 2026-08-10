package Interfas;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PanelOperaciones extends JPanel implements ActionListener
{
    private InterfazBiblioteca principal;

    public PanelOperaciones( InterfazBiblioteca pPrincipal )
    {
        principal = pPrincipal;
        setBorder( new TitledBorder( "Operaciones" ) );
        setLayout( new BorderLayout( ) );
        setPreferredSize( new Dimension( 150, 0 ) );

        // Columna vertical de botones, alineada arriba dentro del panel derecho
        JPanel columna = new JPanel( new GridLayout( 9, 1, 5, 8 ) );

        crearBoton( columna, "Agregar" );
        crearBoton( columna, "Ver Libro" );
        crearBoton( columna, "Ver Todos" );
        crearBoton( columna, "Actualizar" );
        crearBoton( columna, "Eliminar" );
        crearBoton( columna, "Calificar" );
        crearBoton( columna, "Prestar" );
        crearBoton( columna, "Limpiar" );
        crearBoton( columna, "Salir" );

        add( columna, BorderLayout.NORTH );
    }

    private void crearBoton( JPanel contenedor, String texto )
    {
        JButton boton = new JButton( texto );
        boton.setActionCommand( texto );
        boton.addActionListener( this );
        contenedor.add( boton );
    }

    @Override
    public void actionPerformed( ActionEvent e )
    {
        String comando = e.getActionCommand( );

        if( comando.equals( "Agregar" ) ) principal.agregarLibro( );
        else if( comando.equals( "Ver Libro" ) ) principal.verLibro( );
        else if( comando.equals( "Ver Todos" ) ) principal.verTodos( );
        else if( comando.equals( "Actualizar" ) ) principal.actualizarLibro( );
        else if( comando.equals( "Eliminar" ) ) principal.eliminarLibro( );
        else if( comando.equals( "Calificar" ) ) principal.calificarLibro( );
        else if( comando.equals( "Prestar" ) ) principal.prestarLibro( );
        else if( comando.equals( "Limpiar" ) ) principal.limpiar( );
        else if( comando.equals( "Salir" ) ) System.exit( 0 );
    }
}