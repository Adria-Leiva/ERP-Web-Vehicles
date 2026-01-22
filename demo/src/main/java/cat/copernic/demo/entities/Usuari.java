package cat.copernic.demo.entities;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Entity
@Table(name = "usuaris")
@Inheritance(strategy = InheritanceType.JOINED)
public class Usuari {

    @Id
    @Column(length = 9, nullable = true, unique = true)
    private String dni;

    @Column(nullable = true)
    private String nom;

    @Column(nullable = true)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private java.time.LocalDate dataCaducitatDni;

    @Lob
    @Column(name = "foto", columnDefinition = "MEDIUMBLOB", nullable = true)
    private byte[] foto;

    @Column(nullable = true)
    private String tipusLlicencia;

    @Column(nullable = true)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private java.time.LocalDate dataCaducitatLlicencia;
    
    @Lob
    @Column(name = "fotoLlicencia", columnDefinition = "MEDIUMBLOB", nullable = true)
    private byte[] fotoLlicencia;

    @Column(unique = true, nullable = true)
    private String numeroTargetaCredit;

    @Column(nullable = true)
    private String adrecaDomicili;

    @Column(nullable = true, unique = true)
    private String email;

    @Column(nullable = true)
    private String password;

    @Column(nullable = true)
    private String telefon;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Rol rol = Rol.NO_REGISTRAT; // NO_REGISTRAT, CLIENT, AGENT, ADMIN
    
    // Constructor vacío
    public Usuari() {}

    // Getters y Setters
    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public LocalDate getDataCaducitatDni() { return dataCaducitatDni; }
    public void setDataCaducitatDni(LocalDate dataCaducitatDni) { this.dataCaducitatDni = dataCaducitatDni; }

    public byte[] getFoto() { return foto; }
    public void setFoto(byte[] foto) { this.foto = foto; }

    public String getTipusLlicencia() { return tipusLlicencia; }
    public void setTipusLlicencia(String tipusLlicencia) { this.tipusLlicencia = tipusLlicencia; }

    public LocalDate getDataCaducitatLlicencia() { return dataCaducitatLlicencia; }
    public void setDataCaducitatLlicencia(LocalDate dataCaducitatLlicencia) { this.dataCaducitatLlicencia = dataCaducitatLlicencia; }

    public byte[] getFotoLlicencia() { return fotoLlicencia; }
    public void setFotoLlicencia(byte[] fotoLlicencia) { this.fotoLlicencia = fotoLlicencia; }

    public String getNumeroTargetaCredit() { return numeroTargetaCredit; }
    public void setNumeroTargetaCredit(String numeroTargetaCredit) { this.numeroTargetaCredit = numeroTargetaCredit; }

    public String getAdrecaDomicili() { return adrecaDomicili; }
    public void setAdrecaDomicili(String adrecaDomicili) { this.adrecaDomicili = adrecaDomicili; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getTelefon() { return telefon; }
    public void setTelefon(String telefon) { this.telefon = telefon; }

    public Rol getRol() { return rol; }
    public void setRol(Rol rol) { this.rol = rol; }

    // ROL
    public enum Rol {
        ADMIN,
        AGENT,
        CLIENT,
        NO_REGISTRAT
    }   
}   