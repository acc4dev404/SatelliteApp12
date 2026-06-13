package ru.bmstu.service.satellite;

import ru.bmstu.exception.SpaceOperationException;
import ru.bmstu.entity.SatelliteEntity;
import ru.bmstu.param.SatelliteParam;

/**
 * <p> Сервис для создания спутников различных типов. </p>
 *
 * <p> Реализует паттерн "Стратегия" (Strategy) - выбор подходящей фабрики
 * делегируется алгоритму, основанному на типе параметра. </p>
 */
public interface ISatelliteService {

    /**
     * <p> Создает спутник на основе переданных параметров. </p>
     *
     * <p> Автоматически выбирает подходящую фабрику по типу спутника
     * и делегирует создание ей. </p>
     *
     * @param param параметры для создания спутника
     * @return созданная JPA-сущность спутника
     * @throws SpaceOperationException если не найдена фабрика для указанного типа или параметры некорректны
     */
    SatelliteEntity createSatellite(SatelliteParam param);
}