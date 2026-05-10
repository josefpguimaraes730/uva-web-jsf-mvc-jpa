package joseguimaraes730.uva.br.repository;

import jakarta.persistence.EntityManager;
import joseguimaraes730.uva.br.model.Resultado;
import java.io.Serializable;

public class ResultadoRepository implements Serializable {
    private static final long serialVersionUID = 1L;

    private EntityManager em;

    public ResultadoRepository(EntityManager em) {
        this.em = em;
    }

    public void salvar(Resultado resultado) {
        this.em.persist(resultado);
    }
}
