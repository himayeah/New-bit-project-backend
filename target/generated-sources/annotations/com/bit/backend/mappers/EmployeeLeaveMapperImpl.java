package com.bit.backend.mappers;

import com.bit.backend.dtos.EmployeeLeaveDto;
import com.bit.backend.entities.EmployeeLeaveEntity;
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
public class EmployeeLeaveMapperImpl implements EmployeeLeaveMapper {

    @Override
    public EmployeeLeaveDto toEmployeeLeaveDto(EmployeeLeaveEntity employeeLeaveEntity) {
        if ( employeeLeaveEntity == null ) {
            return null;
        }

        EmployeeLeaveDto employeeLeaveDto = new EmployeeLeaveDto();

        employeeLeaveDto.setEmployeeName( employeeLeaveEntityEmployeeRegEntityEmployeeName( employeeLeaveEntity ) );
        employeeLeaveDto.setEndDate( employeeLeaveEntity.getEndDate() );
        employeeLeaveDto.setId( employeeLeaveEntity.getId() );
        employeeLeaveDto.setLeaveType( employeeLeaveEntity.getLeaveType() );
        employeeLeaveDto.setReason( employeeLeaveEntity.getReason() );
        employeeLeaveDto.setStartDate( employeeLeaveEntity.getStartDate() );

        return employeeLeaveDto;
    }

    @Override
    public EmployeeLeaveEntity toEmployeeLeaveEntity(EmployeeLeaveDto employeeLeaveDto) {
        if ( employeeLeaveDto == null ) {
            return null;
        }

        EmployeeLeaveEntity employeeLeaveEntity = new EmployeeLeaveEntity();

        employeeLeaveEntity.setEndDate( employeeLeaveDto.getEndDate() );
        employeeLeaveEntity.setId( employeeLeaveDto.getId() );
        employeeLeaveEntity.setLeaveType( employeeLeaveDto.getLeaveType() );
        employeeLeaveEntity.setReason( employeeLeaveDto.getReason() );
        employeeLeaveEntity.setStartDate( employeeLeaveDto.getStartDate() );

        return employeeLeaveEntity;
    }

    @Override
    public List<EmployeeLeaveDto> toEmployeeLeaveDtoList(List<EmployeeLeaveEntity> employeeLeaveEntityList) {
        if ( employeeLeaveEntityList == null ) {
            return null;
        }

        List<EmployeeLeaveDto> list = new ArrayList<EmployeeLeaveDto>( employeeLeaveEntityList.size() );
        for ( EmployeeLeaveEntity employeeLeaveEntity : employeeLeaveEntityList ) {
            list.add( toEmployeeLeaveDto( employeeLeaveEntity ) );
        }

        return list;
    }

    private String employeeLeaveEntityEmployeeRegEntityEmployeeName(EmployeeLeaveEntity employeeLeaveEntity) {
        if ( employeeLeaveEntity == null ) {
            return null;
        }
        EmployeeRegEntity employeeRegEntity = employeeLeaveEntity.getEmployeeRegEntity();
        if ( employeeRegEntity == null ) {
            return null;
        }
        String employeeName = employeeRegEntity.getEmployeeName();
        if ( employeeName == null ) {
            return null;
        }
        return employeeName;
    }
}
