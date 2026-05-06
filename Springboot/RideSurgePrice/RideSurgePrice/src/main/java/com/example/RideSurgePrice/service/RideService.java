package com.example.RideSurgePrice.service;

import com.example.RideSurgePrice.Model.Ride;
import com.example.RideSurgePrice.dto.RideResponse;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class RideService {

    List<Ride> rides= Arrays.asList(new Ride(1,200,true,60),new Ride(2,150,false,40),new Ride(3,300,true,80));
    public RideResponse getSurgeRides()
    {
        List<Ride> surgedrides  =rides.stream().filter(r->r.isPeakTime() && r.getDemand()>50).map(f->{ f.setFare(f.getFare()+(f.getFare()*0.25)); return f;}).toList();
        double totalfare=surgedrides.stream().mapToDouble(Ride::getFare).sum();
        return new RideResponse(surgedrides.size(),totalfare,surgedrides);
    }



}
