package me.deecaad.core.compatibility;

import com.cjcrafter.foliascheduler.util.MinecraftVersions;
import org.jetbrains.annotations.Nullable;

public class CompatibilitySetup {

    /**
     * Example return values:
     * 
     * <pre>
     * v1_8_R2
     * v1_11_R1
     * v1_13_R3
     * </pre>
     *
     * @return the server version as string
     */
    public String getVersionAsString() {
        String version = MinecraftVersions.getCurrent().toProtocolString();
        // FoliaScheduler <= 0.8.0 has no data for MC 26.x and reports protocol -1,
        // producing "v26_2_R-1" / "v26_3_R-1". A '-' is illegal in a Java class
        // name, so normalize the trailing "R-1" to "R1" to match the real
        // v26_2_R1 / v26_3_R1 platform modules.
        if (version != null && version.endsWith("R-1")) {
            version = version.substring(0, version.length() - 3) + "R1";
        }
        return version;
    }

    /**
     * @param interfaceClazz the compatibility interface type
     * @param directory the directory in code where compatibility should exist
     * @return the compatible version from given directory
     */
    @Nullable public <T> T getCompatibleVersion(Class<T> interfaceClazz, String directory) {
        String version = getVersionAsString();
        Class<?> compatibilityClass;
        try {
            compatibilityClass = Class.forName(directory + "." + version, false, interfaceClazz.getClassLoader());
        } catch (ClassNotFoundException e) {
            return null;
        }
        try {
            return interfaceClazz.cast(compatibilityClass.getConstructor().newInstance());
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException("Found compatibility class " + compatibilityClass.getName() + " but failed to instantiate it", e);
        }
    }
}