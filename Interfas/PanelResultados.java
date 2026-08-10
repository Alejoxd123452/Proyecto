package Interfas;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class PanelResultados extends JPanel
{
    private JTextArea txtResultados;

    public PanelResultados( )
    {
        setBorder( new TitledBorder( "Consola de Resultados" ) );
        setLayout( new BorderLayout( ) );

        // Ahora la tabla central muestra el catálogo, así que esta consola
        // solo necesita espacio para mensajes de estado cortos.
        txtResultados = new JTextArea( 4, 20 );
        txtResultados.setEditable( false );
        txtResultados.setLineWrap( true );
        txtResultados.setWrapStyleWord( true );
        txtResultados.setBackground( new Color( 240, 240, 240 ) );

        JScrollPane scroll = new JScrollPane( txtResultados );
        add( scroll, BorderLayout.CENTER );
    }

    public void mostrarMensaje( String mensaje )
    {
        txtResultados.setText( mensaje );
    }

    public void limpiar( )
    {
        txtResultados.setText( "" );
    }
}