
package com.example.repository;
import com.example.model.UsuarioModel;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;


public interface UsuarioRepository extends JpaRepository<UsuarioModel, Long> {
    Optional<UsuarioModel> findByEmail(String email);
    boolean existsByEmail(String email);
//esse find by email é para quando o usuario for logar, ele vai procurar no banco de dados se existe um usuario com aquele email, e o exists by email é para quando o usuario for se cadastrar, ele vai verificar se ja existe um usuario com aquele email, caso exista ele nao deixa cadastrar.

}
