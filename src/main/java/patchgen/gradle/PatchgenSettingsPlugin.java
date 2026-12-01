package patchgen.gradle;

import org.gradle.api.Plugin;
import org.gradle.api.initialization.Settings;

/** Compatibility entry point for builds that previously required an MCP parent project. */
public class PatchgenSettingsPlugin implements Plugin<Settings> {
    @Override public void apply(Settings settings) {
        // mcp-gradle configures the pipeline directly in the game project.
    }
}
