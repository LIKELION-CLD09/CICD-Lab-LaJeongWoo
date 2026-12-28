package la.owl.internal_reservation.core.domain.member.models;

import org.jspecify.annotations.Nullable;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import la.owl.internal_reservation.core.domain.base.BaseEntity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "member")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Member extends BaseEntity {
  @Column(
      name = "email",
      unique = true,
      nullable = false
  )
  private String email;

  @Column(
      name = "password",
      nullable = false
  )
  private String password;

  @Column(
      name = "member_name",
      nullable = false
  )
  private String memberName;

  @Enumerated(EnumType.STRING)
  @Column(
      name = "role",
      nullable = false
  )
  private MemberRole role;

  @Embedded
  @Nullable
  private RefreshToken refreshToken;

  /**
   * 일반 멤버 생성
   */
  public static Member createMember(
      String email,
      String password,
      String memberName
  ) {
    Member m = new Member();
    m.setEmail(email);
    m.setPassword(password);
    m.setMemberName(memberName);
    m.setRole(MemberRole.ROLE_USER);

    return m;
  }

  /**
   * 관리자 멤버 생성
   */
  public static Member createAdmin(
      String email,
      String password,
      String memberName
  ) {
    Member m = new Member();
    m.setEmail(email);
    m.setPassword(password);
    m.setMemberName(memberName);
    m.setRole(MemberRole.ROLE_ADMIN);

    return m;
  }
}
