package Interfas;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class PanelDatosLibro extends JPanel
{
    // Nombres de operación, se usan como claves del CardLayout
    public static final String AGREGAR    = "Agregar";
    public static final String VER_LIBRO  = "Ver Libro";
    public static final String VER_TODOS  = "Ver Todos";
    public static final String ACTUALIZAR = "Actualizar";
    public static final String ELIMINAR   = "Eliminar";
    public static final String CALIFICAR  = "Calificar";
    public static final String PRESTAR    = "Prestar";
    private static final String VACIO     = "Vacio";

    private JTextField txtCodigo;
    private JTextField txtTitulo;
    private JTextField txtNuevoTitulo;
    private JComboBox<Double> cbCalificacion;

    private JPanel panelCodigo;
    private JPanel panelCampos;
    private CardLayout cardLayout;

    public PanelDatosLibro( )
    {
        setBorder( new TitledBorder( "Datos del Libro" ) );
        setLayout( new BorderLayout( 8, 8 ) );

        // El código es el único campo que se necesita casi siempre,
        // así que queda fijo arriba en vez de ir dentro de las tarjetas.
        panelCodigo = new JPanel( new BorderLayout( 8, 8 ) );
        panelCodigo.add( new JLabel( "Código:" ), BorderLayout.WEST );
        txtCodigo = new JTextField( );
        panelCodigo.add( txtCodigo, BorderLayout.CENTER );
        add( panelCodigo, BorderLayout.NORTH );

        cardLayout = new CardLayout( );
        panelCampos = new JPanel( cardLayout );

        JPanel pAgregar = new JPanel( new BorderLayout( 8, 8 ) );
        pAgregar.add( new JLabel( "Título:" ), BorderLayout.WEST );
        txtTitulo = new JTextField( );
        pAgregar.add( txtTitulo, BorderLayout.CENTER );
        panelCampos.add( pAgregar, AGREGAR );

        JPanel pActualizar = new JPanel( new BorderLayout( 8, 8 ) );
        pActualizar.add( new JLabel( "Nuevo Título:" ), BorderLayout.WEST );
        txtNuevoTitulo = new JTextField( );
        pActualizar.add( txtNuevoTitulo, BorderLayout.CENTER );
        panelCampos.add( pActualizar, ACTUALIZAR );

        JPanel pCalificar = new JPanel( new BorderLayout( 8, 8 ) );
        pCalificar.add( new JLabel( "Calificación:" ), BorderLayout.WEST );
        Double[] notas = { 1.0, 2.0, 3.0, 4.0, 5.0 };
        cbCalificacion = new JComboBox<>( notas );
        pCalificar.add( cbCalificacion, BorderLayout.CENTER );
        panelCampos.add( pCalificar, CALIFICAR );

        panelCampos.add( new JPanel( ), VER_LIBRO );
        panelCampos.add( new JPanel( ), ELIMINAR );
        panelCampos.add( new JPanel( ), PRESTAR );
        panelCampos.add( new JPanel( ), VACIO );

        add( panelCampos, BorderLayout.CENTER );

        mostrarCampos( VACIO );
    }
    public void mostrarCampos( String operacion )
    {
        boolean esVerTodos = VER_TODOS.equals( operacion );
        panelCodigo.setVisible( !esVerTodos );

        String tarjeta = esVerTodos ? VACIO : operacion;
        cardLayout.show( panelCampos, tarjeta );

        revalidate( );
        repaint( );
    }

    public void setCodigo( String codigo ) { txtCodigo.setText( codigo ); }

    public String darTitulo( ) { return txtTitulo.getText( ).trim( ); }
    public String darCodigo( ) { return txtCodigo.getText( ).trim( ); }
    public String darNuevoTitulo( ) { return txtNuevoTitulo.getText( ).trim( ); }
    public Double darCalificacion( ) { return (Double) cbCalificacion.getSelectedItem( ); }

    public void limpiar( )
    {
        txtCodigo.setText( "" );
        txtTitulo.setText( "" );
        txtNuevoTitulo.setText( "" );
        cbCalificacion.setSelectedIndex( 0 );
    }
}