package joseguimaraes730.uva.br.model;

import jakarta.persistence.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name = "resultado_geracao")
public class Resultado implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "dtInsert", nullable = false)
    private Date dtInsert;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "dtUpdate", nullable = false)
    private Date dtUpdate;

    @Column(name = "limite_maximo", nullable = false, precision = 10, scale = 2)
    private BigDecimal limiteMaximo;

    @Column(name = "numero_gerado", nullable = false, precision = 10, scale = 2)
    private BigDecimal numeroAleatorio;

    public Resultado() {
        this.dtInsert = new Date();
        this.dtUpdate = new Date();
    }

    public Resultado(double limiteMaximo, double numeroAleatorio) {
        this.limiteMaximo = BigDecimal.valueOf(limiteMaximo);
        this.numeroAleatorio = BigDecimal.valueOf(numeroAleatorio);
        this.dtInsert = new Date();
        this.dtUpdate = new Date();
    }

    public long getId() {
        return id;
    }

    public Date getDtInsert() {
        return dtInsert;
    }

    public Date getDtUpdate() {
        return dtUpdate;
    }

    public BigDecimal getLimiteMaximo() {
        return limiteMaximo;
    }

    public BigDecimal getNumeroAleatorio() {
        return numeroAleatorio;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((id == null) ? 0 : id.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Resultado other = (Resultado) obj;
        if (id == null) {
            if (other.id != null)
                return false;
        } else if (!id.equals(other.id))
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "Resultado ["
                + "id=" + id
                + ", limiteMaximo=" + limiteMaximo
                + ", numeroAleatorio=" + numeroAleatorio
                + ", dataHoraGeracao=" + dtInsert
                + "]";
    }
}
