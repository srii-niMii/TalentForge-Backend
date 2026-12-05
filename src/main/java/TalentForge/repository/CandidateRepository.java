
package TalentForge.repository;

import TalentForge.entity.Candidate;
import TalentForge.entity.Job;
import TalentForge.entity.User;
import TalentForge.enums.CandidateStage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CandidateRepository extends JpaRepository<Candidate, Long> {

    List<Candidate> findByJob(Job job);

    List<Candidate> findByCurrentStage(CandidateStage stage);

    List<Candidate> findByJobAndCurrentStage(
            Job job,
            CandidateStage stage
    );

    List<Candidate> findByNameContainingIgnoreCase(String name);

    List<Candidate> findByJobCreatedBy(User user);

    List<Candidate> findByEmail(String email);

    boolean existsByEmailAndJob(String email, Job job);

    boolean existsByEmail(String email);

    @Modifying(flushAutomatically = true)
    @Query("UPDATE Candidate c SET c.job = NULL WHERE c.job.id = :jobId")
    int clearJobFromCandidates(@Param("jobId") Long jobId);
}