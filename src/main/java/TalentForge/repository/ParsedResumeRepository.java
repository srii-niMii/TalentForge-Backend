package TalentForge.repository;

import TalentForge.entity.Candidate;
import TalentForge.entity.ParsedResume;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ParsedResumeRepository
        extends JpaRepository<ParsedResume, Long> {

    Optional<ParsedResume> findByCandidate(Candidate candidate);
}