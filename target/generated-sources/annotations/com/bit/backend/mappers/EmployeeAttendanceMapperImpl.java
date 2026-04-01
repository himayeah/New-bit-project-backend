package com.bit.backend.mappers;

import com.bit.backend.dtos.EmployeeAttendanceDto;
import com.bit.backend.entities.EmployeeAttendanceEntity;
import com.bit.backend.entities.EmployeeRegEntity;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.45.0.v20260224-0835, environment: Java 21.0.10 (Eclipse Adoptium)"
)
@Component
public class EmployeeAttendanceMapperImpl implements EmployeeAttendanceMapper {

    @Override
    public EmployeeAttendanceDto toEmployeeAttendanceDto(EmployeeAttendanceEntity employeeAttendanceEntity) {
        if ( employeeAttendanceEntity == null ) {
            return null;
        }

        EmployeeAttendanceDto.EmployeeAttendanceDtoBuilder employeeAttendanceDto = EmployeeAttendanceDto.builder();

        employeeAttendanceDto.employeeId( employeeAttendanceEntityEmployeeRegEntityId( employeeAttendanceEntity ) );
        employeeAttendanceDto.employeeName( employeeAttendanceEntityEmployeeRegEntityEmployeeName( employeeAttendanceEntity ) );
        employeeAttendanceDto.checkInTime( employeeAttendanceEntity.getCheckInTime() );
        employeeAttendanceDto.checkOutTime( employeeAttendanceEntity.getCheckOutTime() );
        employeeAttendanceDto.id( employeeAttendanceEntity.getId() );
        employeeAttendanceDto.status( employeeAttendanceEntity.getStatus() );

        return employeeAttendanceDto.build();
    }

    @Override
    public EmployeeAttendanceEntity toEmployeeAttendanceEntity(EmployeeAttendanceDto employeeAttendanceDto) {
        if ( employeeAttendanceDto == null ) {
            return null;
        }

        EmployeeAttendanceEntity employeeAttendanceEntity = new EmployeeAttendanceEntity();

        employeeAttendanceEntity.setEmployeeRegEntity( employeeAttendanceDtoToEmployeeRegEntity( employeeAttendanceDto ) );
        employeeAttendanceEntity.setCheckInTime( employeeAttendanceDto.getCheckInTime() );
        employeeAttendanceEntity.setCheckOutTime( employeeAttendanceDto.getCheckOutTime() );
        employeeAttendanceEntity.setId( employeeAttendanceDto.getId() );
        employeeAttendanceEntity.setStatus( employeeAttendanceDto.getStatus() );

        return employeeAttendanceEntity;
    }

    @Override
    public List<EmployeeAttendanceDto> toEmployeeAttendanceDtoList(List<EmployeeAttendanceEntity> employeeAttendanceEntityList) {
        if ( employeeAttendanceEntityList == null ) {
            return null;
        }

        List<EmployeeAttendanceDto> list = new ArrayList<EmployeeAttendanceDto>( employeeAttendanceEntityList.size() );
        for ( EmployeeAttendanceEntity employeeAttendanceEntity : employeeAttendanceEntityList ) {
            list.add( toEmployeeAttendanceDto( employeeAttendanceEntity ) );
        }

        return list;
    }

    private Long employeeAttendanceEntityEmployeeRegEntityId(EmployeeAttendanceEntity employeeAttendanceEntity) {
        if ( employeeAttendanceEntity == null ) {
            return null;
        }
        EmployeeRegEntity employeeRegEntity = employeeAttendanceEntity.getEmployeeRegEntity();
        if ( employeeRegEntity == null ) {
            return null;
        }
        Long id = employeeRegEntity.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String employeeAttendanceEntityEmployeeRegEntityEmployeeName(EmployeeAttendanceEntity employeeAttendanceEntity) {
        if ( employeeAttendanceEntity == null ) {
            return null;
        }
        EmployeeRegEntity employeeRegEntity = employeeAttendanceEntity.getEmployeeRegEntity();
        if ( employeeRegEntity == null ) {
            return null;
        }
        String employeeName = employeeRegEntity.getEmployeeName();
        if ( employeeName == null ) {
            return null;
        }
        return employeeName;
    }

    protected EmployeeRegEntity employeeAttendanceDtoToEmployeeRegEntity(EmployeeAttendanceDto employeeAttendanceDto) {
        if ( employeeAttendanceDto == null ) {
            return null;
        }

        EmployeeRegEntity employeeRegEntity = new EmployeeRegEntity();

        employeeRegEntity.setId( employeeAttendanceDto.getEmployeeId() );
        employeeRegEntity.setEmployeeName( employeeAttendanceDto.getEmployeeName() );

        return employeeRegEntity;
    }
}
