package ec.edu.uce.avanzada.domain.model;

import java.time.LocalDate;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Table(name = "pedidos")
@Entity
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pedi_id")
    private Integer id;

    @Column(name = "pedi_fecha")
    private LocalDate fecha;

    @Column(name = "pedi_numero")
    private String numero;

    //Un solo cliente, muchos a uno
    //mappedBy: Nombre del atributo que gestiona la relacion (se va a relacionar con la otra entidad)
    @ManyToOne
    @JoinColumn(name = "pedi_id_cliente")
    private Cliente cliente;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    @Override
    public String toString() {
        return "Pedido [id=" + id + ", fecha=" + fecha + ", numero=" + numero + "]";
    }

    


    //uno a muchos: Cliente (uno) -> Pedidos (muchos) (OneToMany)
    //muchos a uno: Pedidos (muchos) -> Cliente (uno)   (ManyToOne)
}
