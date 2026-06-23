
package selecciones;

/**
 *
 * @author jos Arias
 */
public enum Grupos{
        A("GRUPO A"),B("GRUPO B"),C("GRUPO C"),D("GRUPO D"),E("GRUPO F"),
        G("GRUPO G"),H("GRUPO H"),I("GRUPO I"),J("GRUPO J"),K("GRUPO K"),
                                                            L("GRUPO L");
        private String grupo;

        public String getGrupo() {
            return grupo;
        }
    private Grupos(String grupo){
        this.grupo = grupo;
    }   
    }

