package ru.bmstu.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;
import ru.bmstu.model.satellite.Satellite;

import java.util.List;
import java.util.Map;

/**
 * <p> DTO для ответа со статусом группировки. </p>
 */
@Getter
@ToString
@AllArgsConstructor
public class ConstellationStatusResponse {

    /** Название группировки. */
    private final String constellationName;

    /** Количество спутников в группировке. */
    private final int satelliteCount;

    /** Карта статусов спутников (имя -> состояние). */
    private final Map<String, String> satelliteStatuses;

    /** Карта уровней заряда спутников (имя -> уровень). */
    private final Map<String, Double> batteryLevels;
}