package Interfas;

import World.*;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import java.awt.*;

public class InterfazBiblioteca extends JFrame
{
    private SistemaBiblioteca sistema;

    private PanelDatosLibro  panelDatos;
    private PanelOperaciones panelOperaciones;
    private PanelResultados  panelResultados;
    private Panellistalibros panelLista;

    public InterfazBiblioteca( )
    {
        try { sistema = new SistemaBiblioteca( ); }
        catch ( Exception e ) { System.exit( 1 ); }

        setTitle( "Gestión de Biblioteca Completa" );
        setSize( 760, 560 );
        setResizable( false );
        setDefaultCloseOperation( EXIT_ON_CLOSE );
        setLayout( new BorderLayout( ) );

        panelDatos = new PanelDatosLibro( );
        add( panelDatos, BorderLayout.NORTH );

        panelLista = new Panellistalibros( );
        add( panelLista, BorderLayout.CENTER );

        panelOperaciones = new PanelOperaciones( this );
        add( panelOperaciones, BorderLayout.EAST );

        panelResultados = new PanelResultados( );
        add( panelResultados, BorderLayout.SOUTH );
        
        panelLista.agregarListenerSeleccion( this::alSeleccionarFila );

        actualizarTabla( );
        setLocationRelativeTo( null );
    }

    private void alSeleccionarFila( ListSelectionEvent e )
    {
        if( e.getValueIsAdjusting( ) ) return;
        String codigo = panelLista.darCodigoSeleccionado( );
        if( codigo != null ) panelDatos.setCodigo( codigo );
    }

    private void actualizarTabla( )
    {
        panelLista.actualizar( sistema.darLibros( ) );
    }

    public void agregarLibro( )
    {
        panelDatos.mostrarCampos( PanelDatosLibro.AGREGAR );

        String titulo = panelDatos.darTitulo( );
        String codigo = panelDatos.darCodigo( );

        if( titulo.isEmpty( ) || codigo.isEmpty( ) )
        {
            panelResultados.mostrarMensaje( "Completa Título y Código, luego presiona \"Agregar\" de nuevo." );
            return;
        }

        try
        {
            sistema.agregarLibro( titulo, codigo );
            panelResultados.mostrarMensaje( "Libro agregado exitosamente:\n" + titulo );
            actualizarTabla( );
        }
        catch ( Exception e ) { mostrarError( e.getMessage( ) ); }
    }

    public void verLibro( )
    {
        panelDatos.mostrarCampos( PanelDatosLibro.VER_LIBRO );

        String codigo = panelDatos.darCodigo( );
        if( codigo.isEmpty( ) )
        {
            panelResultados.mostrarMensaje( "Selecciona un libro en la lista o escribe su código." );
            return;
        }

        try { panelResultados.mostrarMensaje( sistema.verLibro( codigo ) ); }
        catch ( Exception e ) { mostrarError( e.getMessage( ) ); }
    }

    public void verTodos( )
    {
        panelDatos.mostrarCampos( PanelDatosLibro.VER_TODOS );
        actualizarTabla( );
        panelResultados.mostrarMensaje( "Mostrando " + sistema.darLibros( ).size( ) + " libro(s) en la lista central." );
    }

    public void actualizarLibro( )
    {
        panelDatos.mostrarCampos( PanelDatosLibro.ACTUALIZAR );

        String codigo = panelDatos.darCodigo( );
        String nuevoTitulo = panelDatos.darNuevoTitulo( );

        if( codigo.isEmpty( ) || nuevoTitulo.isEmpty( ) )
        {
            panelResultados.mostrarMensaje( "Selecciona el libro en la lista, escribe el Nuevo Título y presiona \"Actualizar\" de nuevo." );
            return;
        }

        try
        {
            sistema.actualizarLibro( codigo, nuevoTitulo );
            panelResultados.mostrarMensaje( "Libro actualizado correctamente." );
            actualizarTabla( );
        }
        catch ( Exception e ) { mostrarError( e.getMessage( ) ); }
    }

    public void eliminarLibro( )
    {
        panelDatos.mostrarCampos( PanelDatosLibro.ELIMINAR );

        String codigo = panelDatos.darCodigo( );
        if( codigo.isEmpty( ) )
        {
            panelResultados.mostrarMensaje( "Selecciona un libro en la lista para eliminarlo." );
            return;
        }

        try
        {
            sistema.eliminarLibro( codigo );
            panelResultados.mostrarMensaje( "Libro eliminado del sistema." );
            actualizarTabla( );
        }
        catch ( Exception e ) { mostrarError( e.getMessage( ) ); }
    }

    public void calificarLibro( )
    {
        panelDatos.mostrarCampos( PanelDatosLibro.CALIFICAR );

        String codigo = panelDatos.darCodigo( );
        Double nota = panelDatos.darCalificacion( );

        if( codigo.isEmpty( ) )
        {
            panelResultados.mostrarMensaje( "Selecciona un libro, elige la calificación y presiona \"Calificar\" de nuevo." );
            return;
        }

        try
        {
            sistema.calificarLibro( codigo, nota );
            panelResultados.mostrarMensaje( "Calificación sumada de " + nota + " registrada al libro " + codigo );
            actualizarTabla( );
        }
        catch ( Exception e ) { mostrarError( e.getMessage( ) ); }
    }

    public void prestarLibro( )
    {
        panelDatos.mostrarCampos( PanelDatosLibro.PRESTAR );

        String codigo = panelDatos.darCodigo( );
        if( codigo.isEmpty( ) )
        {
            panelResultados.mostrarMensaje( "Selecciona un libro en la lista para prestarlo." );
            return;
        }

        try
        {
            panelResultados.mostrarMensaje( sistema.registrarPrestamo( codigo ) );
            actualizarTabla( );
        }
        catch ( Exception e ) { mostrarError( e.getMessage( ) ); }
    }

    public void limpiar( )
    {
        panelDatos.limpiar( );
        panelResultados.limpiar( );
        panelDatos.mostrarCampos( "Vacio" );
    }

    private void mostrarError( String mensaje )
    {
        JOptionPane.showMessageDialog( this, mensaje, "Error", JOptionPane.ERROR_MESSAGE );
    }

    public static void main( String[] args )
    {
        InterfazBiblioteca interfaz = new InterfazBiblioteca( );
        interfaz.setVisible( true );
    }
}