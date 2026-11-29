package fr.zankia.svshaman.entity;

import java.util.Map;

public class SVEffect {
    private final int duration;
    private final int amplifier;
    private final long timeout;
    private final float probability;

    public SVEffect(Map<String, ?> properties) {
        this.duration = ((int) properties.get("duration")) * 20;
        this.amplifier = ((int) properties.get("amplifier")) - 1;
        this.timeout = ((int) properties.get("timeout")) * 20L;
        this.probability = properties.containsKey("probability") ? (float) properties.get("probability") : 1f;
    }

    public int getDuration() {
        return duration;
    }

    public int getAmplifier() {
        return amplifier;
    }

    public long getTimeout() {
        return timeout;
    }

    public float getProbability() {
        return probability;
    }
}
