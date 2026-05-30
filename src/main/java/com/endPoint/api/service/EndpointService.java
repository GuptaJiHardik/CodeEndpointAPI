package com.endPoint.api.service;

import com.endPoint.api.entity.EndPointEntity;
import com.endPoint.api.repository.EndpointRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EndpointService {

    @Autowired
    private EndpointRepo endPointRepo;

    public void saveUser(String code) {

        EndPointEntity user = new EndPointEntity();
        user.setName(code);
        endPointRepo.save(user);
    }

    public String getCode(Long Id) {
        return endPointRepo.findById(Id)
                .orElseThrow(() -> new RuntimeException("Code not found"))
                .getName();
    }

    public String getAllCodes() {

        List<EndPointEntity> codes = endPointRepo.findAll();

        StringBuilder sb = new StringBuilder();

        for (EndPointEntity code : codes) {
            sb.append("ID : ")
                    .append(code.getId())
                    .append("\n");

            sb.append(code.getName())
                    .append("\n");

            sb.append("\n---------------------------------------X-X-X-X-X-X-X-X-X-X-X-X-X-------------------------------------------------\n\n");
        }

        return sb.toString();
    }
}
