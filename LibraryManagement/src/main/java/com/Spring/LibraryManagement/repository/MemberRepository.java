package com.Spring.LibraryManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Spring.LibraryManagement.entit.Member;

@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {
}
