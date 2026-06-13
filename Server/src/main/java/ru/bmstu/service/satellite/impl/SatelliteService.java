package ru.bmstu.service.satellite.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.bmstu.exception.SpaceOperationException;
import ru.bmstu.factory.impl.CommunicationSatelliteFactory;
import ru.bmstu.factory.impl.ImagingSatelliteFactory;
import ru.bmstu.entity.ConstellationEntity;
import ru.bmstu.entity.SatelliteEntity;
import ru.bmstu.param.CommunicationSatelliteParam;
import ru.bmstu.param.ImagingSatelliteParam;
import ru.bmstu.param.SatelliteParam;
import ru.bmstu.repository.SatelliteRepository;
import ru.bmstu.service.satellite.ISatelliteService;

import java.util.Optional;

@Service
public class SatelliteService implements ISatelliteService {

    private static final Logger log = LoggerFactory.getLogger(SatelliteService.class);

    private final CommunicationSatelliteFactory communicationFactory;
    private final ImagingSatelliteFactory imagingFactory;
    private final SatelliteRepository satelliteRepository;

    public SatelliteService(CommunicationSatelliteFactory communicationFactory,
                            ImagingSatelliteFactory imagingFactory,
                            SatelliteRepository satelliteRepository) {
        this.communicationFactory = communicationFactory;
        this.imagingFactory = imagingFactory;
        this.satelliteRepository = satelliteRepository;
    }

    @Override
    @Transactional
    public SatelliteEntity createSatellite(SatelliteParam param) {
        String satelliteName = param.getName();

        Optional<SatelliteEntity> existingSatellite = satelliteRepository.findByName(satelliteName);
        if (existingSatellite.isPresent()) {
            log.warn("⚠️ Спутник с именем {} уже существует, возвращаем существующий", satelliteName);
            return existingSatellite.get();
        }

        SatelliteEntity satellite;
        if (param instanceof CommunicationSatelliteParam) {
            satellite = communicationFactory.createSatelliteEntity(param);
        } else if (param instanceof ImagingSatelliteParam) {
            satellite = imagingFactory.createSatelliteEntity(param);
        } else {
            throw new SpaceOperationException("Неподдерживаемый тип параметров: " + param.getClass().getSimpleName());
        }

        log.info("✅ Создан новый спутник: {}", satelliteName);
        return satelliteRepository.save(satellite);
    }
}