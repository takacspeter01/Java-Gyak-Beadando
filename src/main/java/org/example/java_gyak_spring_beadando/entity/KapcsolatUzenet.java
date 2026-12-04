package org.example.java_gyak_spring_beadando.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

@Entity
@Table(name = "kapcsolat_uzenet")
public class KapcsolatUzenet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "A név megadása kötelező.")
    @Size(max = 100, message = "A név legfeljebb 100 karakter lehet.")
    @Column(nullable = false, length = 100)
    private String nev;

    @NotBlank(message = "Az e-mail cím megadása kötelező.")
    @Email(message = "Érvényes e-mail címet adj meg.")
    @Size(max = 150, message = "Az e-mail cím legfeljebb 150 karakter lehet.")
    @Column(nullable = false, length = 150)
    private String email;

    @NotBlank(message = "A tárgy megadása kötelező.")
    @Size(max = 150, message = "A tárgy legfeljebb 150 karakter lehet.")
    @Column(nullable = false, length = 150)
    private String targy;

    @NotBlank(message = "Az üzenet szövege nem lehet üres.")
    @Size(max = 2000, message = "Az üzenet legfeljebb 2000 karakter lehet.")
    @Column(nullable = false, length = 2000)
    private String uzenet;

    @Column(nullable = false)
    private LocalDateTime kuldveEkkor = LocalDateTime.now();

    @PrePersist
    protected void onCreate() {
        if (kuldveEkkor == null) {
            kuldveEkkor = LocalDateTime.now();
        }
    }

    // getterek, setterek
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNev() { return nev; }
    public void setNev(String nev) { this.nev = nev; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTargy() { return targy; }
    public void setTargy(String targy) { this.targy = targy; }

    public String getUzenet() { return uzenet; }
    public void setUzenet(String uzenet) { this.uzenet = uzenet; }

    public LocalDateTime getKuldveEkkor() { return kuldveEkkor; }
    public void setKuldveEkkor(LocalDateTime kuldveEkkor) { this.kuldveEkkor = kuldveEkkor; }
}
