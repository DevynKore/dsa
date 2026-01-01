import java.util.Arrays;

/**
 * Test program that uses a Cache to store Webpage objects created by a WebpageGenerator.
 * 
 * Usage:
 *   java CacheExperiment <cache-size> <number-of-Webpages> 
 *                       <standard-deviation> <debug-level=0..3> [<seed>]
 *
 * Debug Level:
 *  0 => Prints only cache stats.
 *  1 => Prints the Webpage distribution (frequency) then stats.
 *  2 => Prints summarized content of each page then stats.
 *  3 => Prints full content of each page then stats.
 */
public class CacheExperiment {

    public static void main(String[] args) {
        // Check for the minimum required arguments
        if (args.length < 4) {
            System.err.println("Usage: java CacheExperiment <cache-size> <number-of-Webpages> "
                + "<standard-deviation> <debug-level=0..3> [<seed>]");
            System.exit(1);
        }

        // Parse required arguments
        int cacheSize         = Integer.parseInt(args[0]);
        int numWebpages       = Integer.parseInt(args[1]);
        double stddev         = Double.parseDouble(args[2]);
        int debugLevel        = Integer.parseInt(args[3]);

        // [Optional] seed argument
        Long seed = null; 
        if (args.length >= 5) {
            seed = Long.parseLong(args[4]);
        }

        // Create webpage generator
        WebpageGenerator generator;
        if (seed == null) {
            // No seed => random
            generator = new WebpageGenerator(numWebpages, stddev);
        } else {
            // With seed => reproducible random
            generator = new WebpageGenerator(numWebpages, stddev, seed);
        }

        // Create the cache
        Cache<String, Webpage> cache = new Cache<>(cacheSize);

        // Capture start time
        long startTime = System.currentTimeMillis();

        // Process the specified number of webpage lookups
        for (int i = 0; i < numWebpages; i++) {
            // 1) Generate next URL
            String url = generator.getURL();

            // 2) Try to get Webpage from the cache
            Webpage page = cache.get(url);

            // 3) If not in cache, read/generate and add to cache
            if (page == null) {
                page = generator.readPage(url); 
                cache.add(page);
            }
            // For debug, you might print something per iteration if you like (optional)
        }

        // Capture end time
        long endTime = System.currentTimeMillis();
        long elapsed = endTime - startTime;

        // Debug-level-based output
        switch (debugLevel) {
            case 0:
                // Just print stats
                break;
            case 1:
                // Print the Webpage distribution/frequency then stats
                System.out.println("=== Webpage Frequency Distribution ===");
                generator.getWebpageDatabasePings();  
                break;
            case 2:
                // Print summarized content of each page then stats
                System.out.println("=== Summaries of Generated Webpages ===");
                generator.printWebpages(2); // 2 means "summarized"
                break;
            case 3:
                // Print full content
                System.out.println("=== Full Content of Generated Webpages ===");
                generator.printWebpages(3); // 3 means "full"
                break;
            default:
                System.err.println("Invalid debug level: " + debugLevel);
        }

        // Print total time
        System.out.printf("Time elapsed: %.1f milliseconds%n", (double) elapsed);

        // Finally, print cache stats (hit ratio, etc.)
        // Your Cache's toString() presumably prints hits, references, etc.
        System.out.println(cache.toString());
    }
}
