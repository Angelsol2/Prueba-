package prueba2;

import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JTextField;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import java.awt.Shape;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.geom.GeneralPath;
import javax.swing.Timer;

public class Spinnertumba extends JPanel implements java.io.Serializable {

    private int valorActual = 0;
    private int valorAnterior = 0;
    private int offset = 0;
    private boolean animarHaciaAbajo = true;
    private Timer timerAnimacion;
    private boolean editando = false; // 

    private JTextField campoTexto;
    private JButton btnMenos, btnMas;

    public Spinnertumba() {
        this(0);
    }

    public Spinnertumba(int valorInicial) {
        this.valorActual = valorInicial;
        this.valorAnterior = valorInicial;
        setPreferredSize(new Dimension(200, 250));

        setOpaque(false);
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        btnMenos = new JButton("-");
        btnMas = new JButton("+");
        campoTexto = new JTextField(String.valueOf(valorActual), 3);

        Color colorTexto = new Color(230, 230, 230);
        Color colorFondoBtns = new Color(30, 30, 30, 150);
        Font fuenteGotica = new Font("Old English Text MT", Font.BOLD, 24);

        styleComponent(btnMenos, colorFondoBtns, colorTexto, fuenteGotica);
        styleComponent(btnMas, colorFondoBtns, colorTexto, fuenteGotica);


        campoTexto.setOpaque(false);
        campoTexto.setBackground(new Color(0, 0, 0, 0));
        campoTexto.setForeground(new Color(0, 0, 0, 0)); 
        campoTexto.setCaretColor(Color.WHITE);
        campoTexto.setBorder(null);
        campoTexto.setHorizontalAlignment(JTextField.CENTER);
        campoTexto.setFont(fuenteGotica);
        campoTexto.addFocusListener(new FocusAdapter() {
            
            // Eventos
            @Override
            public void focusGained(FocusEvent e) {
                editando = true;
                campoTexto.setForeground(Color.WHITE); 
                repaint();
            }
            
            @Override
            public void focusLost(FocusEvent e) {
                editando = false;
                actualizarValorManual();
                campoTexto.setForeground(new Color(0, 0, 0, 0)); 
                repaint();
            }
        });
        
        campoTexto.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    campoTexto.transferFocus(); 
                }
            }
        });

        btnMenos.addActionListener(e -> {
            campoTexto.transferFocus();
            valorAnterior = valorActual;
            valorActual--;
            animarHaciaAbajo = false;
            iniciarAnimacion();
        });

        btnMas.addActionListener(e -> {
            campoTexto.transferFocus();
            valorAnterior = valorActual;
            valorActual++;
            animarHaciaAbajo = true;
            iniciarAnimacion();
        });

        gbc.anchor = GridBagConstraints.SOUTH;
        gbc.weighty = 1.0;
        gbc.insets = new Insets(0, 5, 15, 5);
        gbc.gridx = 0; gbc.gridy = 0; add(btnMenos, gbc);
        gbc.gridx = 1; gbc.gridy = 0; add(campoTexto, gbc);
        gbc.gridx = 2; gbc.gridy = 0; add(btnMas, gbc);
    }

    
    // metodos auxiliares
    private void actualizarValorManual() {
        try {
            valorActual = Integer.parseInt(campoTexto.getText());
            valorAnterior = valorActual;
        } catch (NumberFormatException e) {
            campoTexto.setText(String.valueOf(valorActual));
        }
    }

    private void iniciarAnimacion() {
        offset = 0;
        if (timerAnimacion != null && timerAnimacion.isRunning()) {
            timerAnimacion.stop();
        }

        timerAnimacion = new Timer(15, e -> {
            int salto = Math.max(20, (int) (getHeight() * 0.25));
            offset += (salto / 8) + 1;
            if (offset >= salto) {
                offset = salto;
                campoTexto.setText(String.valueOf(valorActual));
                timerAnimacion.stop();
            }
            repaint();
        });
        timerAnimacion.start();
    }

    private void styleComponent(javax.swing.JComponent c, Color bg, Color fg, Font fuente) {
        c.setBackground(bg);
        c.setForeground(fg);
        c.setFont(fuente);
        if (c instanceof JButton) {
            JButton b = (JButton) c;
            b.setBorderPainted(false);
            b.setFocusPainted(false);
            b.setContentAreaFilled(false);
        }
    }

    public int getValorActual() { 
        return valorActual; 
    }
    public void setValorActual(int v) {
        this.valorActual = v;
        this.valorAnterior = v;
        campoTexto.setText(String.valueOf(v));
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int ancho = getWidth();
        int alto = getHeight();

        int tamanoFuente = Math.max(14, (int) (alto * 0.12));
        campoTexto.setFont(new Font("Old English Text MT", Font.BOLD, tamanoFuente));

      
        java.awt.GradientPaint piedraIluminada = new java.awt.GradientPaint(
                0, 0, new Color(130, 130, 130),
                0, alto, new Color(15, 15, 15)
        );
 
          //Cordenadas limpias
        GeneralPath tumbaPath = new GeneralPath();
        double margenCruz = ancho * 0.10; 
        double centroIzq = ancho * 0.40; 
        double centroDer = ancho * 0.60;
        double cruzArriba = alto * 0.20; 
        double brazoArriba = alto * 0.40; 
        double brazoAbajo = alto * 0.55;
        double baseTop = alto * 0.75;

        //Forma de la cruz
        tumbaPath.moveTo(margenCruz, brazoArriba);
        tumbaPath.lineTo(centroIzq, brazoArriba);
        tumbaPath.lineTo(centroIzq, cruzArriba); 
        tumbaPath.lineTo(centroDer, cruzArriba);
        tumbaPath.lineTo(centroDer, brazoArriba); 
        tumbaPath.lineTo(ancho - margenCruz, brazoArriba);
        tumbaPath.lineTo(ancho - margenCruz, brazoAbajo); 
        tumbaPath.lineTo(centroDer, brazoAbajo);
        tumbaPath.lineTo(centroDer, baseTop);
        tumbaPath.lineTo(centroIzq, baseTop);
        tumbaPath.lineTo(centroIzq, brazoAbajo);
        tumbaPath.lineTo(margenCruz, brazoAbajo);
        tumbaPath.closePath();

        
       
        double margenBase1 = ancho * 0.15; double margenBase2 = ancho * 0.05;
        double escalon1 = alto * 0.85; double escalon2 = alto * 0.95;

         // Forma de la base
        tumbaPath.moveTo(margenBase1, baseTop); 
        tumbaPath.lineTo(ancho - margenBase1, baseTop);
        tumbaPath.lineTo(ancho - margenBase1, escalon1);
        tumbaPath.lineTo(ancho - margenBase2, escalon1);
        tumbaPath.lineTo(ancho - margenBase2, escalon2); 
        tumbaPath.lineTo(ancho, escalon2);
        tumbaPath.lineTo(ancho, alto);
        tumbaPath.lineTo(0, alto);
        tumbaPath.lineTo(0, escalon2); 
        tumbaPath.lineTo(margenBase2, escalon2);
        tumbaPath.lineTo(margenBase2, escalon1); 
        tumbaPath.lineTo(margenBase1, escalon1);
        tumbaPath.lineTo(margenBase1, baseTop); 
        tumbaPath.closePath();
        
// pintado
        g2d.setPaint(piedraIluminada);
        g2d.fill(tumbaPath);
        
     
          //Las lineas de desgaste de la tumba
        g2d.setColor(new Color(10, 10, 10, 150));
        g2d.setStroke(new java.awt.BasicStroke(1)); 
        g2d.drawLine((int)(centroIzq - 10), (int)brazoArriba, (int)(centroIzq - 15), (int)(brazoArriba + 15));
        g2d.drawLine((int)(centroIzq - 15), (int)(brazoArriba + 15), (int)(centroIzq - 5), (int)(brazoArriba + 20));
        g2d.drawLine((int)(margenBase1 + 10), (int)escalon1, (int)(margenBase1 + 15), (int)(escalon1 + 10));

  
        //Tamaño del pincel y color 
        g2d.setColor(new Color(5, 5, 5));
        g2d.setStroke(new java.awt.BasicStroke(2));
        g2d.draw(tumbaPath);
        
        
        if (valorActual >= 19) {
       g2d.setColor(new Color(10, 10, 10, 170)); 
            g2d.setStroke(new java.awt.BasicStroke(1));  
            g2d.drawLine((int)(centroIzq - 10), (int)brazoArriba, (int)(centroIzq - 15), (int)(brazoArriba + 15));
            g2d.drawLine((int)(centroIzq - 15), (int)(brazoArriba + 15), (int)(centroIzq - 5), (int)(brazoArriba + 20));
            g2d.drawLine((int)(margenBase1 + 10), (int)escalon1, (int)(margenBase1 + 15), (int)(escalon1 + 10));

        
            g2d.drawLine((int)(centroIzq + 10), (int)(brazoAbajo + 5), (int)(centroIzq + 18), (int)(brazoAbajo + 25));
            g2d.drawLine((int)(centroIzq + 18), (int)(brazoAbajo + 25), (int)(centroIzq + 12), (int)(brazoAbajo + 45));
            g2d.drawLine((int)(centroIzq + 18), (int)(brazoAbajo + 25), (int)(centroDer - 5), (int)(brazoAbajo + 35)); 
            g2d.drawLine((int)(centroDer + 8), (int)(brazoArriba + 5), (int)(centroDer + 18), (int)(brazoArriba + 12));
            
       
            g2d.drawLine((int)(centroDer - 8), (int)cruzArriba, (int)centroDer, (int)(cruzArriba + 8));
            g2d.drawLine((int)centroDer, (int)(cruzArriba + 8), (int)(centroDer - 3), (int)(cruzArriba + 12));
            
     
            g2d.drawLine((int)(ancho - margenBase1 - 20), (int)escalon1, (int)(ancho - margenBase1 - 12), (int)(escalon1 + 12));
        }

      
        if (valorActual >= 60) {
 
            g2d.setColor(new Color(5, 5, 5, 220)); 
            g2d.setStroke(new java.awt.BasicStroke(1));
            
            // Grieta que atraviesa todo el brazo izquierdo
            g2d.drawLine((int)(margenCruz + 10), (int)brazoArriba, (int)(margenCruz + 25), (int)brazoAbajo);
            // Fisura mortal bajando desde el techo de la cruz
            g2d.drawLine((int)(centroIzq + 15), (int)cruzArriba, (int)(centroIzq + 10), (int)(cruzArriba + 30));
            g2d.drawLine((int)(centroIzq + 10), (int)(cruzArriba + 30), (int)(centroIzq + 22), (int)(cruzArriba + 50));
            // La base a punto de partirse
            g2d.drawLine((int)(margenBase1 + 40), (int)baseTop, (int)(margenBase1 + 30), (int)escalon1);
            g2d.drawLine((int)(ancho - margenBase2 - 15), (int)escalon2, (int)(ancho - 10), (int)alto);

       
            g2d.setColor(new Color(35, 75, 30, 220)); 
            
          
            g2d.setStroke(new java.awt.BasicStroke(5)); 
            g2d.drawLine((int)(margenBase1), (int)escalon1, (int)(ancho - margenBase1), (int)escalon1);
            g2d.drawLine((int)(margenBase2), (int)escalon2, (int)(ancho * 0.7), (int)escalon2);
            
          
            g2d.setStroke(new java.awt.BasicStroke(2));
            g2d.drawLine((int)centroDer, (int)baseTop, (int)(centroDer - 5), (int)brazoAbajo);
            g2d.drawLine((int)(centroDer - 5), (int)brazoAbajo, (int)centroDer, (int)(brazoAbajo - 25));

       
            g2d.fillOval((int)(centroDer - 14), (int)brazoArriba - 8, 20, 14); 
            g2d.fillOval((int)(centroIzq - 6), (int)brazoAbajo - 5, 18, 12);  
          
            g2d.fillOval((int)(margenCruz - 2), (int)brazoArriba - 3, 25, 8); 
            g2d.fillOval((int)(centroIzq + 5), (int)cruzArriba - 4, 35, 10);  
            g2d.fillOval((int)(ancho - margenCruz - 20), (int)brazoAbajo - 5, 22, 10);
            
         
            g2d.setColor(new Color(65, 120, 55, 200));
            g2d.fillOval((int)(centroDer - 10), (int)brazoArriba - 5, 10, 6);
            g2d.fillOval((int)(centroIzq + 15), (int)cruzArriba - 2, 15, 5);
            g2d.fillOval((int)(margenBase1 + 15), (int)escalon1 - 3, 40, 6);
            g2d.fillOval((int)(margenCruz + 2), (int)brazoArriba - 1, 10, 4);
        }

      
        if (!editando) {
            g2d.setFont(campoTexto.getFont());
            FontMetrics fm = g2d.getFontMetrics();
            int centroY = (int) (alto * 0.91);

            if (timerAnimacion != null && timerAnimacion.isRunning()) {
                
                Shape viejoClip = g2d.getClip();
                int altoClip = (int) (alto * 0.25);
                int inicioClipY = (int) (alto * 0.75);
                g2d.setClip(0, inicioClipY, ancho, altoClip);

                int saltoAnimacion = Math.max(20, (int) (alto * 0.25));
                int yAnterior, yActual;

                if (animarHaciaAbajo) {
                    yAnterior = centroY + offset; yActual = centroY - saltoAnimacion + offset;
                } else {
                    yAnterior = centroY - offset; yActual = centroY + saltoAnimacion - offset;
                }

                String txtAnt = String.valueOf(valorAnterior); String txtAct = String.valueOf(valorActual);
                int xAnt = (ancho - fm.stringWidth(txtAnt)) / 2; int xAct = (ancho - fm.stringWidth(txtAct)) / 2;

            
                g2d.setColor(new Color(0, 0, 0, 200));
                g2d.drawString(txtAnt, xAnt + 2, yAnterior + 2); g2d.drawString(txtAct, xAct + 2, yActual + 2);
                
                g2d.setColor(new Color(230, 230, 230));
                g2d.drawString(txtAnt, xAnt, yAnterior); g2d.drawString(txtAct, xAct, yActual);
                g2d.setClip(viejoClip);
                
            } else {
              
                String txtAct = String.valueOf(valorActual);
                int xAct = (ancho - fm.stringWidth(txtAct)) / 2;
                
            
                g2d.setColor(new Color(0, 0, 0, 200));
                g2d.drawString(txtAct, xAct + 2, centroY + 2);
           
                g2d.setColor(new Color(230, 230, 230));
                g2d.drawString(txtAct, xAct, centroY);
            }
        }
    }
}