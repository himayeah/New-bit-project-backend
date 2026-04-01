package com.bit.backend.mappers;

import com.bit.backend.dtos.AppointmentScheduleDto;
import com.bit.backend.entities.AppointmentScheduleEntity;
import com.bit.backend.entities.ClientRegEntity;
import com.bit.backend.entities.EmployeeRegEntity;
import com.bit.backend.entities.ServiceEntity;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.45.0.v20260224-0835, environment: Java 21.0.10 (Eclipse Adoptium)"
)
@Component
public class AppointmentScheduleMapperImpl implements AppointmentScheduleMapper {

    @Override
    public AppointmentScheduleDto toAppointmentScheduleDto(AppointmentScheduleEntity appointmentScheduleEntity) {
        if ( appointmentScheduleEntity == null ) {
            return null;
        }

        AppointmentScheduleDto appointmentScheduleDto = new AppointmentScheduleDto();

        appointmentScheduleDto.setClientId( appointmentScheduleEntityClientId( appointmentScheduleEntity ) );
        appointmentScheduleDto.setEmployeeId( appointmentScheduleEntityEmployeeId( appointmentScheduleEntity ) );
        appointmentScheduleDto.setEmployeeName( appointmentScheduleEntityEmployeeEmployeeName( appointmentScheduleEntity ) );
        appointmentScheduleDto.setServiceId( appointmentScheduleEntityServiceId( appointmentScheduleEntity ) );
        appointmentScheduleDto.setServiceName( appointmentScheduleEntityServiceServiceName( appointmentScheduleEntity ) );
        appointmentScheduleDto.setAppointmentDate( appointmentScheduleEntity.getAppointmentDate() );
        appointmentScheduleDto.setAppointmentEndTime( appointmentScheduleEntity.getAppointmentEndTime() );
        appointmentScheduleDto.setAppointmentStartTime( appointmentScheduleEntity.getAppointmentStartTime() );
        appointmentScheduleDto.setAppointmentStatus( appointmentScheduleEntity.getAppointmentStatus() );
        appointmentScheduleDto.setBookingSource( appointmentScheduleEntity.getBookingSource() );
        appointmentScheduleDto.setCancellationReason( appointmentScheduleEntity.getCancellationReason() );
        appointmentScheduleDto.setCancelledDate( appointmentScheduleEntity.getCancelledDate() );
        appointmentScheduleDto.setCreatedBy( appointmentScheduleEntity.getCreatedBy() );
        appointmentScheduleDto.setCreatedDate( appointmentScheduleEntity.getCreatedDate() );
        appointmentScheduleDto.setId( appointmentScheduleEntity.getId() );
        appointmentScheduleDto.setNotes( appointmentScheduleEntity.getNotes() );

        appointmentScheduleDto.setClientName( appointmentScheduleEntity.getClient() != null ? appointmentScheduleEntity.getClient().getFirstName() + " " + (appointmentScheduleEntity.getClient().getLastName() != null ? appointmentScheduleEntity.getClient().getLastName() : "") : null );

        return appointmentScheduleDto;
    }

    @Override
    public AppointmentScheduleEntity toAppointmentScheduleEntity(AppointmentScheduleDto appointmentScheduleDto) {
        if ( appointmentScheduleDto == null ) {
            return null;
        }

        AppointmentScheduleEntity appointmentScheduleEntity = new AppointmentScheduleEntity();

        appointmentScheduleEntity.setAppointmentDate( appointmentScheduleDto.getAppointmentDate() );
        appointmentScheduleEntity.setAppointmentEndTime( appointmentScheduleDto.getAppointmentEndTime() );
        appointmentScheduleEntity.setAppointmentStartTime( appointmentScheduleDto.getAppointmentStartTime() );
        appointmentScheduleEntity.setAppointmentStatus( appointmentScheduleDto.getAppointmentStatus() );
        appointmentScheduleEntity.setBookingSource( appointmentScheduleDto.getBookingSource() );
        appointmentScheduleEntity.setCancellationReason( appointmentScheduleDto.getCancellationReason() );
        appointmentScheduleEntity.setCancelledDate( appointmentScheduleDto.getCancelledDate() );
        appointmentScheduleEntity.setCreatedBy( appointmentScheduleDto.getCreatedBy() );
        appointmentScheduleEntity.setCreatedDate( appointmentScheduleDto.getCreatedDate() );
        appointmentScheduleEntity.setId( appointmentScheduleDto.getId() );
        appointmentScheduleEntity.setNotes( appointmentScheduleDto.getNotes() );

        return appointmentScheduleEntity;
    }

    @Override
    public List<AppointmentScheduleDto> toAppointmentScheduleDtoList(List<AppointmentScheduleEntity> appointmentScheduleEntityList) {
        if ( appointmentScheduleEntityList == null ) {
            return null;
        }

        List<AppointmentScheduleDto> list = new ArrayList<AppointmentScheduleDto>( appointmentScheduleEntityList.size() );
        for ( AppointmentScheduleEntity appointmentScheduleEntity : appointmentScheduleEntityList ) {
            list.add( toAppointmentScheduleDto( appointmentScheduleEntity ) );
        }

        return list;
    }

    private Long appointmentScheduleEntityClientId(AppointmentScheduleEntity appointmentScheduleEntity) {
        if ( appointmentScheduleEntity == null ) {
            return null;
        }
        ClientRegEntity client = appointmentScheduleEntity.getClient();
        if ( client == null ) {
            return null;
        }
        Long id = client.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private Long appointmentScheduleEntityEmployeeId(AppointmentScheduleEntity appointmentScheduleEntity) {
        if ( appointmentScheduleEntity == null ) {
            return null;
        }
        EmployeeRegEntity employee = appointmentScheduleEntity.getEmployee();
        if ( employee == null ) {
            return null;
        }
        Long id = employee.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String appointmentScheduleEntityEmployeeEmployeeName(AppointmentScheduleEntity appointmentScheduleEntity) {
        if ( appointmentScheduleEntity == null ) {
            return null;
        }
        EmployeeRegEntity employee = appointmentScheduleEntity.getEmployee();
        if ( employee == null ) {
            return null;
        }
        String employeeName = employee.getEmployeeName();
        if ( employeeName == null ) {
            return null;
        }
        return employeeName;
    }

    private Long appointmentScheduleEntityServiceId(AppointmentScheduleEntity appointmentScheduleEntity) {
        if ( appointmentScheduleEntity == null ) {
            return null;
        }
        ServiceEntity service = appointmentScheduleEntity.getService();
        if ( service == null ) {
            return null;
        }
        Long id = service.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String appointmentScheduleEntityServiceServiceName(AppointmentScheduleEntity appointmentScheduleEntity) {
        if ( appointmentScheduleEntity == null ) {
            return null;
        }
        ServiceEntity service = appointmentScheduleEntity.getService();
        if ( service == null ) {
            return null;
        }
        String serviceName = service.getServiceName();
        if ( serviceName == null ) {
            return null;
        }
        return serviceName;
    }
}
