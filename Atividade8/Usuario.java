package Atividade8;

class Usuario {
    private String login;
    private String senha;
    private int tentativasFalhas;
    private boolean bloqueado;

    public Usuario(String login, String senha) {
        this.login = login;
        this.senha = senha;
        this.tentativasFalhas = 0;
        this.bloqueado = false;
    }

    public boolean autenticar(String senhaDigitada) {
        if (bloqueado) {
            System.out.println("Usuário bloqueado!");
            return false;
        }

        if (this.senha.equals(senhaDigitada)) {
            tentativasFalhas = 0;
            System.out.println("Login realizado com sucesso!");
            return true;
        } else {
            tentativasFalhas++;
            System.out.println("Senha incorreta!");

            if (tentativasFalhas >= 3) {
                bloqueado = true;
                System.out.println("Usuário bloqueado por excesso de tentativas!");
            }

            return false;
        }
    }

    public int getTentativasFalhas() {
        return tentativasFalhas;
    }

    public boolean isBloqueado() {
        return bloqueado;
    }
}