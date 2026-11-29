package local.i_memo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IMemoRepository extends JpaRepository<IMemoEntity, Integer> {
}
