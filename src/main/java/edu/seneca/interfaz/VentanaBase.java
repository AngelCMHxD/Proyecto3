package edu.seneca.interfaz;

import edu.seneca.ClubDeportivoSeneca;
import edu.seneca.modelo.torneos.BonoDescuento;
import edu.seneca.modelo.torneos.Encuentro;
import edu.seneca.modelo.torneos.EstadoTorneo;
import edu.seneca.modelo.torneos.InscripcionTorneo;
import edu.seneca.modelo.torneos.Modalidad;
import edu.seneca.modelo.torneos.TipoCupo;
import edu.seneca.modelo.torneos.TipoTorneo;
import edu.seneca.modelo.torneos.Torneo;
import edu.seneca.modelo.usuarios.Empleado;
import edu.seneca.modelo.usuarios.Socio;
import edu.seneca.modelo.usuarios.Usuario;
import edu.seneca.modelo.ventas.Producto;
import edu.seneca.modelo.ventas.TipoUbicacion;
import edu.seneca.modelo.ventas.Venta;
import edu.seneca.persistencia.PersistenciaClub;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.List;

public abstract class VentanaBase extends JFrame implements ActionListener {

    protected static final String CMD_GUARDAR = "GUARDAR";
    protected static final String CMD_CERRAR_SESION = "CERRAR_SESION";
    protected static final String CMD_SALIR = "SALIR";
    protected static final String CMD_CONSULTAR_TORNEOS = "CONSULTAR_TORNEOS";
    protected static final String CMD_HISTORIAL_TORNEO = "HISTORIAL_TORNEO";
    protected static final String CMD_INSCRIBIR_TORNEO = "INSCRIBIR_TORNEO";
    protected static final String CMD_INSCRIBIR_PAREJA = "INSCRIBIR_PAREJA";
    protected static final String CMD_SALIR_TORNEO = "SALIR_TORNEO";
    protected static final String CMD_COMPRAR = "COMPRAR";

    protected ClubDeportivoSeneca club;
    protected Usuario usuario;
    protected JPanel panelMenu;
    protected JTextArea areaResultado;

    protected VentanaBase(ClubDeportivoSeneca club, Usuario usuario) {
        this.club = club;
        this.usuario = usuario;

        setTitle(club.getNombre() + " - " + titulo());
        setSize(960, 620);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                guardarCambios(false);
                dispose();
                System.exit(0);
            }
        });

        construirEncabezado();
        construirPanelCentral();
        construirPanelMenu();
        agregarBotonesMenu();

        mostrarTexto("Bienvenido(a), " + usuario.getNombre() + " (" + usuario.getClass().getSimpleName() + ").\nSeleccione una opcion del menu izquierdo.");
        setVisible(true);
    }

    protected abstract String titulo();

    protected abstract void agregarBotonesMenu();

    protected abstract void manejarAccion(String comando) throws Exception;

    private void construirEncabezado() {
        JPanel barraSuperior = new JPanel(new BorderLayout());
        barraSuperior.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));

        JLabel infoUsuario = new JLabel(club.getNombre() + " | " + titulo() + " | Usuario: " + usuario.getNombre());
        infoUsuario.setFont(new Font("SansSerif", Font.BOLD, 14));
        barraSuperior.add(infoUsuario, BorderLayout.WEST);

        JPanel botonesDerecha = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        botonesDerecha.add(crearBoton("Guardar", CMD_GUARDAR));
        botonesDerecha.add(crearBoton("Cerrar sesion", CMD_CERRAR_SESION));
        botonesDerecha.add(crearBoton("Salir", CMD_SALIR));
        barraSuperior.add(botonesDerecha, BorderLayout.EAST);

        add(barraSuperior, BorderLayout.NORTH);
    }

    private void construirPanelMenu() {
        panelMenu = new JPanel(new GridLayout(0, 1, 5, 5));
        panelMenu.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 6));
        JScrollPane scrollMenu = new JScrollPane(panelMenu);
        scrollMenu.setPreferredSize(new java.awt.Dimension(260, 0));
        add(scrollMenu, BorderLayout.WEST);
    }

    private void construirPanelCentral() {
        areaResultado = new JTextArea();
        areaResultado.setEditable(false);
        areaResultado.setFont(new Font("Arial", Font.PLAIN, 13));
        areaResultado.setMargin(new java.awt.Insets(10, 10, 10, 10));
        JScrollPane scrollTexto = new JScrollPane(areaResultado);
        scrollTexto.setBorder(BorderFactory.createTitledBorder("Informacion y resultados"));
        add(scrollTexto, BorderLayout.CENTER);
    }

    protected JButton crearBoton(String texto, String comando) {
        JButton boton = new JButton(texto);
        boton.setActionCommand(comando);
        boton.addActionListener(this);
        return boton;
    }

    protected void agregarBotonMenu(String texto, String comando) {
        panelMenu.add(crearBoton(texto, comando));
    }

    protected void mostrarTexto(String texto) {
        areaResultado.setText(texto);
        areaResultado.setCaretPosition(0);
    }

    protected void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Aviso", JOptionPane.WARNING_MESSAGE);
    }

    protected void mostrarInfo(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Informacion", JOptionPane.INFORMATION_MESSAGE);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String comando = e.getActionCommand();
        if (CMD_GUARDAR.equals(comando)) {
            guardarCambios(true);
            return;
        }
        if (CMD_CERRAR_SESION.equals(comando)) {
            guardarCambios(false);
            dispose();
            new VentanaLogin();
            return;
        }
        if (CMD_SALIR.equals(comando)) {
            guardarCambios(false);
            dispose();
            System.exit(0);
            return;
        }

        try {
            manejarAccion(comando);
        } catch (Exception ex) {
            mostrarError(ex.getMessage());
        }
    }

    protected void guardarCambios(boolean mostrarAviso) {
        try {
            PersistenciaClub.guardar(club);
            if (mostrarAviso) {
                mostrarInfo("Cambios guardados en " + PersistenciaClub.ARCHIVO);
            }
        } catch (Exception e) {
            mostrarError("No se pudieron guardar los cambios: " + e.getMessage());
        }
    }

    protected String resumenTorneo(Torneo torneo) {
        return torneo.getId() + " | " + torneo.getNombre() + " | " + torneo.getTipo()
                + " | " + torneo.getDeporte() + " " + torneo.getCategoria()
                + " (" + torneo.getModalidad() + ") | " + torneo.getFecha()
                + " | cupos " + torneo.getInscripciones().size() + "/" + torneo.getCupos()
                + " | " + torneo.getEstado().getTexto();
    }

    protected Torneo seleccionarTorneo(String mensaje, List<Torneo> lista) {
        if (lista.isEmpty()) {
            mostrarError("No hay torneos disponibles");
            return null;
        }
        String[] opciones = new String[lista.size()];
        for (int i = 0; i < lista.size(); i++) {
            opciones[i] = resumenTorneo(lista.get(i));
        }
        String elegido = (String) JOptionPane.showInputDialog(this, mensaje, "Seleccionar torneo", JOptionPane.PLAIN_MESSAGE, null, opciones, opciones[0]);
        if (elegido == null) {
            return null;
        }
        for (int i = 0; i < opciones.length; i++) {
            if (opciones[i].equals(elegido)) {
                return lista.get(i);
            }
        }
        return null;
    }

    protected void consultarTorneos() throws Exception {
        JComboBox<String> comboEstado = new JComboBox<>(new String[] {"Todos", EstadoTorneo.EN_CURSO.getTexto(), EstadoTorneo.FINALIZADO.getTexto()});
        JComboBox<String> comboTipo = new JComboBox<>(new String[] {"Todos", "RECREATIVO", "COMPETITIVO"});
        JTextField campoDeporte = new JTextField();

        JPanel panel = new JPanel(new GridLayout(3, 2, 6, 6));
        panel.add(new JLabel("Estado:"));
        panel.add(comboEstado);
        panel.add(new JLabel("Tipo:"));
        panel.add(comboTipo);
        panel.add(new JLabel("Deporte (opcional):"));
        panel.add(campoDeporte);

        int respuesta = JOptionPane.showConfirmDialog(this, panel, "Consultar torneos", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (respuesta != JOptionPane.OK_OPTION) {
            return;
        }

        String estado = (String) comboEstado.getSelectedItem();
        if ("Todos".equals(estado)) {
            estado = null;
        }

        String tipoTexto = (String) comboTipo.getSelectedItem();
        TipoTorneo tipo = null;
        if (!"Todos".equals(tipoTexto)) {
            tipo = TipoTorneo.valueOf(tipoTexto);
        }

        String deporte = campoDeporte.getText().trim();
        if (deporte.isEmpty()) {
            deporte = null;
        }

        List<Torneo> torneos = club.consultarTorneos(estado, tipo, deporte);
        String texto = "TORNEOS ENCONTRADOS (" + torneos.size() + ")\n";
        texto += "--------------------------------------------------\n";
        if (torneos.isEmpty()) {
            texto += "No hay torneos que coincidan con los filtros.\n";
        } else {
            for (Torneo torneo : torneos) {
                texto += resumenTorneo(torneo) + "\n";
            }
        }
        mostrarTexto(texto);
    }

    protected void verHistorialTorneo() {
        Torneo torneo = seleccionarTorneo("Seleccione el torneo para ver su historial:", club.getTorneos());
        if (torneo == null) {
            return;
        }

        String texto = resumenTorneo(torneo) + "\n\n";
        int libresPreferenciales = torneo.getCuposPreferenciales() - torneo.contarOcupados(TipoCupo.PREFERENCIAL);
        int libresRegulares = torneo.getCuposRegulares() - torneo.contarOcupados(TipoCupo.REGULAR);
        texto += "Cupos libres: " + libresRegulares + " regulares, " + libresPreferenciales + " preferenciales\n";

        if (torneo.getTipo() == TipoTorneo.COMPETITIVO) {
            texto += "Tarifa: " + torneo.getTarifa() + " | Recaudado: " + torneo.getTotalRecaudado() + "\n";
        }

        texto += "\nParticipantes:\n";
        if (torneo.getInscripciones().isEmpty()) {
            texto += "  (ninguno)\n";
        } else {
            for (InscripcionTorneo inscripcion : torneo.getInscripciones()) {
                String nota = "";
                if (torneo.getTipo() == TipoTorneo.COMPETITIVO && !inscripcion.tieneDerechoAPremioEfectivo()) {
                    nota = " - sin derecho a premio en efectivo";
                }
                texto += "  " + inscripcion.getIdPrincipal() + " " + inscripcion.getNombre()
                        + " (cupo " + inscripcion.getTipoCupo() + ")" + nota + "\n";
            }
        }

        texto += "\nEncuentros:\n";
        if (torneo.getEncuentros().isEmpty()) {
            texto += "  (ninguno)\n";
        } else {
            int numero = 1;
            for (Encuentro encuentro : torneo.getEncuentros()) {
                String resultado = "sin resultado";
                if (encuentro.tieneResultado()) {
                    resultado = encuentro.getMarcador() + ", gana " + encuentro.getGanador().getNombre();
                }
                texto += "  " + numero + ". " + encuentro.getParticipanteA().getNombre()
                        + " vs " + encuentro.getParticipanteB().getNombre() + ": " + resultado + "\n";
                numero++;
            }
        }

        texto += "\nPosiciones:\n";
        int puesto = 1;
        for (InscripcionTorneo inscripcion : torneo.getPosiciones()) {
            texto += "  " + puesto + ". " + inscripcion.getNombre()
                    + " (" + torneo.contarVictorias(inscripcion) + " victorias)\n";
            puesto++;
        }

        if (torneo.describirPremio() != null) {
            texto += "\nPremio: " + torneo.describirPremio() + "\n";
        }

        mostrarTexto(texto);
    }

    private boolean confirmarPagoTorneo(Torneo torneo, int jugadoresQuePagan) {
        double tarifa = torneo.getTarifa() * jugadoresQuePagan;
        if (tarifa <= 0) {
            return true;
        }
        int opcion = JOptionPane.showConfirmDialog(this, "Tarifa a pagar: " + tarifa + "\nLa pasarela externa confirmo el pago?", "Confirmar pago", JOptionPane.YES_NO_OPTION);
        return opcion == JOptionPane.YES_OPTION;
    }

    protected void inscribirmeEnTorneo() throws Exception {
        Torneo torneo = seleccionarTorneo("Seleccione el torneo individual:", club.getTorneos());
        if (torneo == null) {
            return;
        }

        int pagan = 1;
        if (usuario instanceof Empleado) {
            pagan = 0;
        }

        boolean preferencial = false;
        if (usuario instanceof Socio) {
            int r = JOptionPane.showConfirmDialog(this, "Solicitar cupo preferencial por ranking?", "Cupo preferencial", JOptionPane.YES_NO_OPTION);
            preferencial = (r == JOptionPane.YES_OPTION);
        }

        boolean pago = confirmarPagoTorneo(torneo, pagan);
        InscripcionTorneo inscripcion;
        if (preferencial) {
            inscripcion = club.inscribirEnCupoPreferencial(torneo.getId(), usuario.getId(), pago);
        } else {
            inscripcion = club.inscribirEnTorneo(torneo.getId(), usuario.getId(), pago);
        }

        mostrarTexto(construirResumenInscripcion(torneo, inscripcion));
    }

    protected void inscribirPareja() throws Exception {
        Torneo torneo = seleccionarTorneo("Seleccione el torneo de dobles:", club.getTorneos());
        if (torneo == null) {
            return;
        }
        if (torneo.getModalidad() != Modalidad.DOBLES) {
            throw new Exception("El torneo " + torneo.getNombre() + " no es de dobles");
        }

        String companero = JOptionPane.showInputDialog(this, "Login, ID o documento del companero:");
        if (companero == null || companero.trim().isEmpty()) {
            return;
        }

        boolean pago = true;
        if (torneo.getTarifa() > 0) {
            int r = JOptionPane.showConfirmDialog(this, "Tarifa por participante (no empleado): " + torneo.getTarifa() + "\nLa pasarela confirmo el pago de la pareja?", "Confirmar pago", JOptionPane.YES_NO_OPTION);
            pago = (r == JOptionPane.YES_OPTION);
        }

        InscripcionTorneo inscripcion = club.inscribirPareja(torneo.getId(), usuario.getId(), companero.trim(), pago);
        mostrarTexto(construirResumenInscripcion(torneo, inscripcion));
    }

    private String construirResumenInscripcion(Torneo torneo, InscripcionTorneo inscripcion) {
        String texto = "Inscripcion confirmada en " + torneo.getNombre() + "\n";
        texto += "Participante(s): " + inscripcion.getNombre() + "\n";
        texto += "Tipo de cupo: " + inscripcion.getTipoCupo() + "\n";
        if (torneo.getTipo() == TipoTorneo.COMPETITIVO) {
            texto += "Tarifa pagada: " + inscripcion.getTarifaPagada() + "\n";
            if (!inscripcion.tieneDerechoAPremioEfectivo()) {
                texto += "Nota: como empleado participa sin derecho a premio en efectivo.\n";
            }
        }
        return texto;
    }

    protected void salirmeDeTorneo() throws Exception {
        List<Torneo> mios = new ArrayList<>();
        for (Torneo torneo : club.getTorneos()) {
            if (torneo.buscarInscripcion(usuario) != null) {
                mios.add(torneo);
            }
        }
        if (mios.isEmpty()) {
            mostrarInfo("No esta inscrito en ningun torneo");
            return;
        }
        Torneo torneo = seleccionarTorneo("Seleccione el torneo del cual desea salir:", mios);
        if (torneo == null) {
            return;
        }
        club.salirDeTorneo(torneo.getId(), usuario.getId());
        mostrarTexto("Inscripcion cancelada: se libero el cupo en " + torneo.getNombre());
    }

    protected void comprar() {
        JDialog dialogo = new JDialog(this, "Comprar en tienda o cafeteria", true);
        dialogo.setSize(580, 440);
        dialogo.setLocationRelativeTo(this);
        dialogo.setLayout(new BorderLayout(8, 8));

        List<String> carrito = new ArrayList<>();
        JTextArea areaCarrito = new JTextArea(8, 40);
        areaCarrito.setEditable(false);

        List<Producto> productos = club.getProductos();
        String[] nombresProductos = new String[productos.size()];
        for (int i = 0; i < productos.size(); i++) {
            Producto p = productos.get(i);
            double precio = p.getPrecioBase() + p.getImpuesto();
            nombresProductos[i] = p.getId() + " - " + p.getNombre() + " ($" + precio + ", stock: " + p.getStock() + ")";
        }

        JComboBox<String> comboProductos = new JComboBox<>(nombresProductos);
        JTextField campoCantidad = new JTextField("1", 4);
        JButton botonAgregar = new JButton("Agregar al carrito");
        botonAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int cantidad = Integer.parseInt(campoCantidad.getText().trim());
                    if (cantidad <= 0) {
                        mostrarError("La cantidad debe ser mayor que 0");
                        return;
                    }
                    Producto seleccionado = productos.get(comboProductos.getSelectedIndex());
                    for (int i = 0; i < cantidad; i++) {
                        carrito.add(seleccionado.getId());
                    }
                    areaCarrito.append(cantidad + " x " + seleccionado.getId() + " " + seleccionado.getNombre() + "\n");
                } catch (NumberFormatException ex) {
                    mostrarError("Ingrese un numero valido en cantidad");
                }
            }
        });

        JPanel panelSeleccion = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelSeleccion.add(new JLabel("Producto:"));
        panelSeleccion.add(comboProductos);
        panelSeleccion.add(new JLabel("Cant:"));
        panelSeleccion.add(campoCantidad);
        panelSeleccion.add(botonAgregar);
        dialogo.add(panelSeleccion, BorderLayout.NORTH);

        JScrollPane scrollCarrito = new JScrollPane(areaCarrito);
        scrollCarrito.setBorder(BorderFactory.createTitledBorder("Carrito"));
        dialogo.add(scrollCarrito, BorderLayout.CENTER);

        JComboBox<String> comboUbicacion = new JComboBox<>(new String[] {"CAFETERIA", "CANCHA_PADEL", "MESA_TECHADA"});
        JComboBox<String> comboMetodo = new JComboBox<>(new String[] {"Tarjeta", "Efectivo"});
        JComboBox<String> comboBono = new JComboBox<>();
        comboBono.addItem("Ninguno");
        JTextField campoPuntos = new JTextField("0");
        JLabel etiquetaPuntos = new JLabel("Puntos a redimir (0):");

        if (usuario instanceof Socio) {
            Socio socio = (Socio) usuario;
            for (BonoDescuento bono : socio.getBonos()) {
                if (!bono.isUsado()) {
                    comboBono.addItem(bono.getId() + " ($" + bono.getValor() + ")");
                }
            }
            etiquetaPuntos.setText("Puntos a redimir (disp: " + socio.getPuntosFidelidad() + "):");
        } else {
            comboBono.setEnabled(false);
            campoPuntos.setEnabled(false);
        }

        JPanel panelOpciones = new JPanel(new GridLayout(5, 2, 6, 6));
        panelOpciones.setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));
        panelOpciones.add(new JLabel("Ubicacion de entrega:"));
        panelOpciones.add(comboUbicacion);
        panelOpciones.add(new JLabel("Metodo de pago:"));
        panelOpciones.add(comboMetodo);
        panelOpciones.add(new JLabel("Bono de descuento:"));
        panelOpciones.add(comboBono);
        panelOpciones.add(etiquetaPuntos);
        panelOpciones.add(campoPuntos);

        JButton botonConfirmar = new JButton("Confirmar compra");
        JButton botonCancelar = new JButton("Cancelar");
        panelOpciones.add(botonConfirmar);
        panelOpciones.add(botonCancelar);
        dialogo.add(panelOpciones, BorderLayout.SOUTH);

        botonCancelar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dialogo.dispose();
            }
        });

        botonConfirmar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    if (carrito.isEmpty()) {
                        mostrarError("El carrito esta vacio");
                        return;
                    }
                    TipoUbicacion ubicacion = TipoUbicacion.valueOf((String) comboUbicacion.getSelectedItem());
                    String metodoPago = (String) comboMetodo.getSelectedItem();
                    String idBono = null;
                    String bonoSeleccionado = (String) comboBono.getSelectedItem();
                    if (bonoSeleccionado != null && !"Ninguno".equals(bonoSeleccionado)) {
                        idBono = bonoSeleccionado.split(" ")[0];
                    }
                    int puntos = 0;
                    if (usuario instanceof Socio) {
                        puntos = Integer.parseInt(campoPuntos.getText().trim());
                    }

                    if (club.procesarVenta(usuario.getId(), carrito, metodoPago, ubicacion, idBono, puntos)) {
                        Venta venta = club.getVentas().get(club.getVentas().size() - 1);
                        mostrarTexto("Compra registrada.\nTotal pagado: " + venta.getTotal() + "\nFecha: " + venta.getFecha());
                        dialogo.dispose();
                    } else {
                        mostrarError("Compra rechazada: stock insuficiente o bebida caliente en zona prohibida");
                    }
                } catch (Exception ex) {
                    mostrarError(ex.getMessage());
                }
            }
        });

        dialogo.setVisible(true);
    }
}
