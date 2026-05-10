package joseguimaraes730.uva.br.bean;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import jakarta.persistence.EntityManager;
import joseguimaraes730.uva.br.model.Resultado;
import joseguimaraes730.uva.br.repository.ResultadoRepository;
import joseguimaraes730.uva.br.util.JPAUtil;

import java.io.Serializable;
import java.util.Random;

@Named("geradorNumeroBean")
@RequestScoped
public class RandomNumberBean implements Serializable {
    private static final long serialVersionUID = 1L;

    private Double limiteMaximo;
    private Double numeroAleatorio;

    public String gerarNumero() {
        if (limiteMaximo != null && limiteMaximo > 0) {
            this.numeroAleatorio = Math.random() * limiteMaximo;
            
            EntityManager em = JPAUtil.getEntityManager();
            ResultadoRepository repository = new ResultadoRepository(em);
            
            try {
                em.getTransaction().begin();
                Resultado resultado = new Resultado(limiteMaximo, numeroAleatorio);
                repository.salvar(resultado);
                em.getTransaction().commit();
            } catch (Exception e) {
                if (em.getTransaction().isActive()) {
                    em.getTransaction().rollback();
                }
                throw e;
            } finally {
                em.close();
            }

            return "exibe-numero?faces-redirect=true";
        }
        return null;
    }

    public Double getLimiteMaximo() {
        return limiteMaximo;
    }

    public void setLimiteMaximo(Double limiteMaximo) {
        this.limiteMaximo = limiteMaximo;
    }

    public Double getNumeroAleatorio() {
        return numeroAleatorio;
    }

    public void setNumeroAleatorio(Double numeroAleatorio) {
        this.numeroAleatorio = numeroAleatorio;
    }
}
