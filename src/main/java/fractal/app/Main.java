package fractal.app;

import fractal.cli.CliArguments;
import fractal.cli.CliParser;
import fractal.config.RenderConfig;
import fractal.config.RenderConfigFactory;
import fractal.config.RenderConfigProvider;
import fractal.image.ImageWriter;
import fractal.image.PngImageWriter;
import fractal.render.FlameRenderer;
import fractal.render.RendererProvider;
import fractal.util.ConsoleLogger;
import fractal.util.ExecutionTimer;

public final class Main {

    private final ConsoleLogger logger;
    private final CliParser cliParser;
    private final RenderConfigFactory configFactory;
    private final RendererProvider rendererProvider;
    private final ImageWriter imageWriter;

    public Main(
            ConsoleLogger logger,
            CliParser cliParser,
            RenderConfigFactory configFactory,
            RendererProvider rendererProvider,
            ImageWriter imageWriter) {
        this.logger = logger;
        this.cliParser = cliParser;
        this.configFactory = configFactory;
        this.rendererProvider = rendererProvider;
        this.imageWriter = imageWriter;
    }

    public static void main(String[] args) {
        ConsoleLogger logger = new ConsoleLogger();
        Main app = new Main(
                logger, new CliParser(), new RenderConfigFactory(), new RendererProvider(logger), new PngImageWriter());
        app.run(args);
    }

    private void run(String[] args) {
        try {
            ExecutionTimer timer = new ExecutionTimer();
            timer.start();

            CliArguments cliArguments = cliParser.parse(args);

            RenderConfig baseDefaults = configFactory.defaultConfig();
            RenderConfigProvider provider = new RenderConfigProvider();
            RenderConfig config = provider.build(baseDefaults, cliArguments);
            configFactory.validate(config);

            logger.info("Render started");
            logger.info("Config: " + config);

            FlameRenderer renderer = rendererProvider.get(config);
            var image = renderer.render(config);
            imageWriter.write(config.outputPath(), image);

            logger.info("Render completed in " + timer.elapsedMillis() + " ms");
        } catch (Exception exception) {
            logger.error("Application failed: " + exception.getMessage());
            logger.error("Cause: " + exception.getClass().getName());
        }
    }
}
