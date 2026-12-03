package com.ds.ide.core;

import com.ds.ide.runtime.RuntimeManager;

import java.io.File;
import java.io.IOException;

/** Installs (phase 1 + phase 2) then launches the native Bionic DeepSeek process. */
public final class CoreLauncher {

    private CoreLauncher() {
    }

    public static Process launch(RuntimeManager runtime, File filesDir) throws IOException {
        runtime.installCore();
        runtime.installEnvInBackground();
        File launchDir = runtime.getDefaultWorkspaceDir();
        if (launchDir != null && !launchDir.isDirectory()) {
            try {
                launchDir.mkdirs();
            } catch (Throwable ignored) {
            }
        }
        if (launchDir == null || !launchDir.isDirectory() || !launchDir.canRead()) {
            launchDir = filesDir;
        }
        ProcessBuilder pb = new ProcessBuilder(runtime.coreCommand());
        pb.directory(launchDir);
        pb.redirectErrorStream(true);
        runtime.applyEnvironment(pb);
        return pb.start();
    }
}
