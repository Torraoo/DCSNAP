package dcsnap;

public interface GameVisualizer {

        void init() throws Exception;
        void render(Game game);
        UserAction pollInput(Game game);
        void close() throws Exception;
}
