/**
 * Watches the search queries
 */
public class Snooper {
    private final WebSearchModel model;

    // Estratégia de filtro para consultas contendo a palavra 'friend'
    private static class FriendFilterStrategy implements WebSearchModel.QueryFilterStrategy {
        @Override
        public boolean isInteresting(String query) {
            return query.toLowerCase().contains("friend");
        }
    }

    // Estratégia de filtro para consultas com mais de 60 caracteres
    private static class LengthyQueryFilterStrategy implements WebSearchModel.QueryFilterStrategy {
        @Override
        public boolean isInteresting(String query) {
            return query.length() > 60;
        }
    }

    public Snooper(WebSearchModel model) {
        this.model = model;

        // Adicionando o observador para consultas com 'friend'
        model.addQueryObserver(new WebSearchModel.QueryObserver() {
            @Override
            public void onQuery(String query) {
                System.out.println("Oh Yes! " + query);
            }
        }, new FriendFilterStrategy());

        // Adicionando o observador para consultas com mais de 60 caracteres
        model.addQueryObserver(new WebSearchModel.QueryObserver() {
            @Override
            public void onQuery(String query) {
                System.out.println("So long.... " + query);
            }
        }, new LengthyQueryFilterStrategy());
    }
}