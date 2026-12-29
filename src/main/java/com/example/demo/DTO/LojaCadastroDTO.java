    package com.example.demo.DTO;
import jakarta.validation.constrainsts.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
@Getter
@Setter



    public class LojaCadastroDTO {
    @NotBlank(message = "O campa razão social é obrigatório")
    @Size(max = 150, message = "A razão social deve ter no máximo 150 caracteres.")
    private String razaoSocial;

    @NotBlank(message = "O nome fantasia é obrigatório.")
    @Size(max = 150, message = "O nome fantasia deve ter no máximo 150 caracteres.")
    private String nomeFantasia;

    @NotBlank(message = "O CNPJ é obrigatório.")
    private String cnpj;

    @NotBlank(message = "O e-mail é obrigatório.")
    @Email(message = "Informe um e-mail válido.")
    @Size(max = 150)
    private String email;

    @Size(max = 20)
    private String telefone;

    @Size(max = 150)
    private String responsavel;

    @Size(max = 255)
    private String endereco;

    
}
