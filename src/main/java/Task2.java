public class Task2 {

    public static String buildTicketId(String base) {
         int id = 253;
        String idGenerate = "id : " + base + id;

        class IdBuilder {
            String idBuild() { return idGenerate + ". new id created"; }
        }

        IdBuilder builder = new IdBuilder();
        return builder.idBuild();
    }


    public Runnable runOnce(){
                return new Runnable() {
                    @Override
                    public void run() {
                        System.out.println("This will run only once");
                    }
                };
    }



}
