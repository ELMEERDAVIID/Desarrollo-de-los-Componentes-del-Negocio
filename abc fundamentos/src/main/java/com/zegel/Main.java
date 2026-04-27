package com.zegel;

import java.util.ArrayList;

// CASO No. 01: SISTEMA DE VEHÍCULOS

class Vehiculo {
    protected String marca;
    protected String modelo;
    protected double velocidad;

    public Vehiculo(String marca, String modelo, double velocidad) {
        this.marca = marca;
        this.modelo = modelo;
        this.velocidad = velocidad;
    }

    public void acelerar() {
        System.out.println("El vehículo acelera de forma general.");
    }
}

class Auto extends Vehiculo {
    private int numeroPuertas;

    public Auto(String marca, String modelo, double velocidad, int numeroPuertas) {
        super(marca, modelo, velocidad);
        this.numeroPuertas = numeroPuertas;
    }

    @Override
    public void acelerar() {
        velocidad = velocidad + 60;
        System.out.println("El auto " + marca + " " + modelo +
                " con " + numeroPuertas + " puertas acelera suavemente. Velocidad: " + velocidad + " km/h");
    }
}

class Moto extends Vehiculo {
    private boolean tieneCasco;

    public Moto(String marca, String modelo, double velocidad, boolean tieneCasco) {
        super(marca, modelo, velocidad);
        this.tieneCasco = tieneCasco;
    }

    @Override
    public void acelerar() {
        velocidad = velocidad + 120;

        if (tieneCasco) {
            System.out.println("La moto " + marca + " " + modelo +
                    " acelera rápidamente con casco. Velocidad: " + velocidad + " km/h");
        } else {
            System.out.println("La moto " + marca + " " + modelo +
                    " acelera rápidamente sin casco. Velocidad: " + velocidad + " km/h");
        }
    }
}

class Camion extends Vehiculo {
    private double capacidadCarga;

    public Camion(String marca, String modelo, double velocidad, double capacidadCarga) {
        super(marca, modelo, velocidad);
        this.capacidadCarga = capacidadCarga;
    }

    @Override
    public void acelerar() {
        velocidad = velocidad + 80;
        System.out.println("El camión " + marca + " " + modelo +
                " con carga de " + capacidadCarga + " toneladas acelera lentamente. Velocidad: " + velocidad + " km/h");
    }
}

// CASO No. 02: SISTEMA DE USUARIOS

class Usuario {
    private String nombre;
    private String email;
    private String password;

    public Usuario(String nombre, String email, String password) {
        this.nombre = nombre;
        this.email = email;
        this.password = password;
    }

    public String verPerfil() {
        return "Nombre: " + nombre + " - Email: " + email;
    }

    protected void cambiarPassword(String nuevaPassword) {
        this.password = nuevaPassword;
    }

    protected String verDatosCompletos() {
        return "Nombre: " + nombre +
                " - Email: " + email +
                " - Password: " + password;
    }
}

class Admin extends Usuario {
    private String nivelAcceso;

    public Admin(String nombre, String email, String password, String nivelAcceso) {
        super(nombre, email, password);
        this.nivelAcceso = nivelAcceso;
    }

    public void cambiarSuPassword(String nuevaPassword) {
        cambiarPassword(nuevaPassword);
        System.out.println("El administrador cambió su contraseña correctamente.");
    }

    public void verTodosLosDatos() {
        System.out.println(verDatosCompletos() + " - Nivel de acceso: " + nivelAcceso);
    }

    @Override
    public String verPerfil() {
        return "Perfil de Admin: " + super.verPerfil();
    }
}

class Cliente extends Usuario {
    private String direccion;

    public Cliente(String nombre, String email, String password, String direccion) {
        super(nombre, email, password);
        this.direccion = direccion;
    }

    @Override
    public String verPerfil() {
        return "Perfil de Cliente: " + super.verPerfil() + " - Dirección: " + direccion;
    }
}

// CLASE PRINCIPAL

public class Main {

    public static void probarVehiculos() {
        ArrayList<Vehiculo> vehiculos = new ArrayList<>();

        vehiculos.add(new Auto("Toyota", "Corolla", 0, 4));
        vehiculos.add(new Moto("Yamaha", "FZ", 0, true));
        vehiculos.add(new Camion("Volvo", "FH", 0, 18.5));

        for (Vehiculo vehiculo : vehiculos) {
            vehiculo.acelerar();
        }
    }

    public static void probarUsuarios() {
        Admin admin = new Admin("David", "dave@gmail.com", "123456", "Alto");
        Cliente cliente = new Cliente("Marisol", "sols@gmail.com", "abcdef", "Av. Colonial # 20");

        ArrayList<Usuario> usuarios = new ArrayList<>();

        usuarios.add(admin);
        usuarios.add(cliente);

        for (Usuario usuario : usuarios) {
            System.out.println(usuario.verPerfil());
        }

        System.out.println("-----------------------------");

        admin.cambiarSuPassword("#User2026$");
        admin.verTodosLosDatos();
    }

    public static void main(String[] args) {
        System.out.println("----- SISTEMA DE VEHÍCULOS -----");
        probarVehiculos();

        System.out.println();

        System.out.println("----- SISTEMA DE USUARIOS -----");
        probarUsuarios();
    }
}