
package com.mycompany.proyectohotelero;

import java.awt.Color;


public class PantallaAdministrador extends javax.swing.JFrame {
    // Ventana Principal del administrador
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(PantallaAdministrador.class.getName());

    
    public PantallaAdministrador() {
        initComponents();
        configuracion();
        setLocationRelativeTo(null);
    }
    public void configuracion(){
        this.setResizable(false);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel7 = new javax.swing.JPanel();
        pnlEstadisticas = new javax.swing.JPanel();
        lblEstadisticas = new javax.swing.JLabel();
        imgEstadisticas = new javax.swing.JLabel();
        pnlTarifas = new javax.swing.JPanel();
        lblTarifas = new javax.swing.JLabel();
        imgTarifas = new javax.swing.JLabel();
        pnlInventario = new javax.swing.JPanel();
        lblInventario = new javax.swing.JLabel();
        imgInventario = new javax.swing.JLabel();
        pnlAuditoria = new javax.swing.JPanel();
        lblAuditoria = new javax.swing.JLabel();
        imgAuditoria = new javax.swing.JLabel();
        pnlCerrarSesion = new javax.swing.JPanel();
        lblCerrarSesion = new javax.swing.JLabel();
        imgCerrarSesion = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(204, 255, 204));
        jPanel1.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel7.setBackground(new java.awt.Color(153, 255, 153));
        jPanel7.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        pnlEstadisticas.setBackground(new java.awt.Color(153, 255, 153));
        pnlEstadisticas.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                pnlEstadisticasMouseMoved(evt);
            }
        });
        pnlEstadisticas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pnlEstadisticasMouseClicked(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                pnlEstadisticasMouseExited(evt);
            }
        });

        lblEstadisticas.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        lblEstadisticas.setText("ESTADISTICAS");
        lblEstadisticas.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                lblEstadisticasMouseMoved(evt);
            }
        });
        lblEstadisticas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblEstadisticasMouseClicked(evt);
            }
        });

        imgEstadisticas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/imgEstadisticas.png"))); // NOI18N

        javax.swing.GroupLayout pnlEstadisticasLayout = new javax.swing.GroupLayout(pnlEstadisticas);
        pnlEstadisticas.setLayout(pnlEstadisticasLayout);
        pnlEstadisticasLayout.setHorizontalGroup(
            pnlEstadisticasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlEstadisticasLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(imgEstadisticas)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblEstadisticas, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14))
        );
        pnlEstadisticasLayout.setVerticalGroup(
            pnlEstadisticasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlEstadisticasLayout.createSequentialGroup()
                .addContainerGap(10, Short.MAX_VALUE)
                .addGroup(pnlEstadisticasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlEstadisticasLayout.createSequentialGroup()
                        .addComponent(imgEstadisticas)
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlEstadisticasLayout.createSequentialGroup()
                        .addComponent(lblEstadisticas, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18))))
        );

        pnlTarifas.setBackground(new java.awt.Color(153, 255, 153));
        pnlTarifas.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                pnlTarifasMouseMoved(evt);
            }
        });
        pnlTarifas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pnlTarifasMouseClicked(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                pnlTarifasMouseExited(evt);
            }
        });

        lblTarifas.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        lblTarifas.setText("AJUSTAR TARIFAS");
        lblTarifas.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                lblTarifasMouseMoved(evt);
            }
        });
        lblTarifas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblTarifasMouseClicked(evt);
            }
        });

        imgTarifas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/imgTARIFAS.png"))); // NOI18N

        javax.swing.GroupLayout pnlTarifasLayout = new javax.swing.GroupLayout(pnlTarifas);
        pnlTarifas.setLayout(pnlTarifasLayout);
        pnlTarifasLayout.setHorizontalGroup(
            pnlTarifasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlTarifasLayout.createSequentialGroup()
                .addContainerGap(14, Short.MAX_VALUE)
                .addComponent(imgTarifas)
                .addGap(18, 18, 18)
                .addComponent(lblTarifas, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        pnlTarifasLayout.setVerticalGroup(
            pnlTarifasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTarifasLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlTarifasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(imgTarifas)
                    .addComponent(lblTarifas, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(17, Short.MAX_VALUE))
        );

        pnlInventario.setBackground(new java.awt.Color(153, 255, 153));
        pnlInventario.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                pnlInventarioMouseMoved(evt);
            }
        });
        pnlInventario.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pnlInventarioMouseClicked(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                pnlInventarioMouseExited(evt);
            }
        });

        lblInventario.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        lblInventario.setText("INVENTARIO");
        lblInventario.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                lblInventarioMouseMoved(evt);
            }
        });
        lblInventario.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblInventarioMouseClicked(evt);
            }
        });

        imgInventario.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/imgINVENTARIO.png"))); // NOI18N

        javax.swing.GroupLayout pnlInventarioLayout = new javax.swing.GroupLayout(pnlInventario);
        pnlInventario.setLayout(pnlInventarioLayout);
        pnlInventarioLayout.setHorizontalGroup(
            pnlInventarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlInventarioLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(imgInventario, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblInventario, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25, 25, 25))
        );
        pnlInventarioLayout.setVerticalGroup(
            pnlInventarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInventarioLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlInventarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(imgInventario)
                    .addComponent(lblInventario, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(17, Short.MAX_VALUE))
        );

        pnlAuditoria.setBackground(new java.awt.Color(153, 255, 153));
        pnlAuditoria.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                pnlAuditoriaMouseMoved(evt);
            }
        });
        pnlAuditoria.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pnlAuditoriaMouseClicked(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                pnlAuditoriaMouseExited(evt);
            }
        });

        lblAuditoria.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        lblAuditoria.setText("AUDITORIA");
        lblAuditoria.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                lblAuditoriaMouseMoved(evt);
            }
        });
        lblAuditoria.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblAuditoriaMouseClicked(evt);
            }
        });

        imgAuditoria.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/imgAuditoria.png"))); // NOI18N

        javax.swing.GroupLayout pnlAuditoriaLayout = new javax.swing.GroupLayout(pnlAuditoria);
        pnlAuditoria.setLayout(pnlAuditoriaLayout);
        pnlAuditoriaLayout.setHorizontalGroup(
            pnlAuditoriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlAuditoriaLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(imgAuditoria, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(lblAuditoria, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30))
        );
        pnlAuditoriaLayout.setVerticalGroup(
            pnlAuditoriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlAuditoriaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlAuditoriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(imgAuditoria)
                    .addComponent(lblAuditoria, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(16, Short.MAX_VALUE))
        );

        pnlCerrarSesion.setBackground(new java.awt.Color(153, 255, 153));
        pnlCerrarSesion.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                pnlCerrarSesionMouseMoved(evt);
            }
        });
        pnlCerrarSesion.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pnlCerrarSesionMouseClicked(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                pnlCerrarSesionMouseExited(evt);
            }
        });

        lblCerrarSesion.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        lblCerrarSesion.setText("CERRAR SESIÓN");
        lblCerrarSesion.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                lblCerrarSesionMouseMoved(evt);
            }
        });
        lblCerrarSesion.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblCerrarSesionMouseClicked(evt);
            }
        });

        imgCerrarSesion.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/imgCerrarSesion.png"))); // NOI18N

        javax.swing.GroupLayout pnlCerrarSesionLayout = new javax.swing.GroupLayout(pnlCerrarSesion);
        pnlCerrarSesion.setLayout(pnlCerrarSesionLayout);
        pnlCerrarSesionLayout.setHorizontalGroup(
            pnlCerrarSesionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlCerrarSesionLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(imgCerrarSesion, javax.swing.GroupLayout.DEFAULT_SIZE, 65, Short.MAX_VALUE)
                .addGap(28, 28, 28)
                .addComponent(lblCerrarSesion, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        pnlCerrarSesionLayout.setVerticalGroup(
            pnlCerrarSesionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlCerrarSesionLayout.createSequentialGroup()
                .addGroup(pnlCerrarSesionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlCerrarSesionLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(imgCerrarSesion))
                    .addGroup(pnlCerrarSesionLayout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(lblCerrarSesion, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(15, 15, 15))
        );

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(pnlAuditoria, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnlEstadisticas, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnlTarifas, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnlInventario, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnlCerrarSesion, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(0, 33, Short.MAX_VALUE))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(pnlEstadisticas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(pnlTarifas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addComponent(pnlInventario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(pnlAuditoria, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(pnlCerrarSesion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(55, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, 330, 590));

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/imgLogoGrande.jpg"))); // NOI18N
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 160, -1, -1));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        lblTitulo.setFont(new java.awt.Font("Verdana", 1, 18)); // NOI18N
        lblTitulo.setText("\"HOLA, ADMINISTRADOR\"");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(137, Short.MAX_VALUE)
                .addComponent(lblTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 296, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(97, 97, 97))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(41, 41, 41)
                .addComponent(lblTitulo)
                .addContainerGap(43, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 30, 530, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 917, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 645, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void pnlTarifasMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlTarifasMouseMoved
        pnlTarifas.setBackground(Color.WHITE);
    }//GEN-LAST:event_pnlTarifasMouseMoved

    private void pnlTarifasMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlTarifasMouseExited
        pnlTarifas.setBackground(new Color(153,255,153));
    }//GEN-LAST:event_pnlTarifasMouseExited

    private void pnlInventarioMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlInventarioMouseMoved
        pnlInventario.setBackground(Color.WHITE);       
    }//GEN-LAST:event_pnlInventarioMouseMoved

    private void pnlInventarioMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlInventarioMouseExited
        pnlInventario.setBackground(new Color(153,255,153));
    }//GEN-LAST:event_pnlInventarioMouseExited

    private void pnlEstadisticasMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlEstadisticasMouseMoved
        pnlEstadisticas.setBackground(Color.WHITE);
    }//GEN-LAST:event_pnlEstadisticasMouseMoved

    private void pnlEstadisticasMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlEstadisticasMouseExited
        pnlEstadisticas.setBackground(new Color(153,255,153));
    }//GEN-LAST:event_pnlEstadisticasMouseExited

    private void pnlAuditoriaMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlAuditoriaMouseMoved
        pnlAuditoria.setBackground(Color.WHITE);
    }//GEN-LAST:event_pnlAuditoriaMouseMoved

    private void pnlAuditoriaMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlAuditoriaMouseExited
        pnlAuditoria.setBackground(new Color(153,255,153));
    }//GEN-LAST:event_pnlAuditoriaMouseExited

    private void pnlCerrarSesionMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlCerrarSesionMouseMoved
        pnlCerrarSesion.setBackground(Color.WHITE);
    }//GEN-LAST:event_pnlCerrarSesionMouseMoved

    private void pnlCerrarSesionMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlCerrarSesionMouseExited
        pnlCerrarSesion.setBackground(new Color(153,255,153));
    }//GEN-LAST:event_pnlCerrarSesionMouseExited

    private void pnlEstadisticasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlEstadisticasMouseClicked
        Estadistica EST = new Estadistica();
        EST.setVisible(true);
    }//GEN-LAST:event_pnlEstadisticasMouseClicked

    private void lblEstadisticasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblEstadisticasMouseClicked
        Estadistica EST = new Estadistica();
        EST.setVisible(true);
    }//GEN-LAST:event_lblEstadisticasMouseClicked

    private void pnlTarifasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlTarifasMouseClicked
        ModificarTarifas TRF = new ModificarTarifas();
        TRF.setVisible(true);
    }//GEN-LAST:event_pnlTarifasMouseClicked

    private void lblTarifasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblTarifasMouseClicked
        ModificarTarifas TRF = new ModificarTarifas();
        TRF.setVisible(true);
    }//GEN-LAST:event_lblTarifasMouseClicked

    private void pnlInventarioMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlInventarioMouseClicked
        Inventario INV = new Inventario();
        INV.setVisible(true);
    }//GEN-LAST:event_pnlInventarioMouseClicked

    private void lblInventarioMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblInventarioMouseClicked
        Inventario INV = new Inventario();
        INV.setVisible(true);
    }//GEN-LAST:event_lblInventarioMouseClicked

    private void pnlAuditoriaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlAuditoriaMouseClicked
        Auditoria AUD = new Auditoria();
        AUD.setVisible(true);
    }//GEN-LAST:event_pnlAuditoriaMouseClicked

    private void lblAuditoriaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblAuditoriaMouseClicked
        Auditoria AUD = new Auditoria();
        AUD.setVisible(true);
    }//GEN-LAST:event_lblAuditoriaMouseClicked

    private void pnlCerrarSesionMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlCerrarSesionMouseClicked
        this.dispose();
    }//GEN-LAST:event_pnlCerrarSesionMouseClicked

    private void lblCerrarSesionMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblCerrarSesionMouseClicked
        this.dispose();
    }//GEN-LAST:event_lblCerrarSesionMouseClicked

    private void lblEstadisticasMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblEstadisticasMouseMoved
        pnlEstadisticas.setBackground(Color.WHITE);
    }//GEN-LAST:event_lblEstadisticasMouseMoved

    private void lblTarifasMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblTarifasMouseMoved
        pnlTarifas.setBackground(Color.WHITE);
    }//GEN-LAST:event_lblTarifasMouseMoved

    private void lblInventarioMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblInventarioMouseMoved
        pnlInventario.setBackground(Color.WHITE);
    }//GEN-LAST:event_lblInventarioMouseMoved

    private void lblAuditoriaMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblAuditoriaMouseMoved
        pnlAuditoria.setBackground(Color.WHITE);
    }//GEN-LAST:event_lblAuditoriaMouseMoved

    private void lblCerrarSesionMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblCerrarSesionMouseMoved
        pnlCerrarSesion.setBackground(Color.WHITE);
    }//GEN-LAST:event_lblCerrarSesionMouseMoved

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new PantallaAdministrador().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel imgAuditoria;
    private javax.swing.JLabel imgCerrarSesion;
    private javax.swing.JLabel imgEstadisticas;
    private javax.swing.JLabel imgInventario;
    private javax.swing.JLabel imgTarifas;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JLabel lblAuditoria;
    private javax.swing.JLabel lblCerrarSesion;
    private javax.swing.JLabel lblEstadisticas;
    private javax.swing.JLabel lblInventario;
    private javax.swing.JLabel lblTarifas;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel pnlAuditoria;
    private javax.swing.JPanel pnlCerrarSesion;
    private javax.swing.JPanel pnlEstadisticas;
    private javax.swing.JPanel pnlInventario;
    private javax.swing.JPanel pnlTarifas;
    // End of variables declaration//GEN-END:variables
}
