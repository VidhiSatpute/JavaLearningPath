-- Oracle Procedure to update vehicle status
create or replace procedure updatevehiclestatus (
   p_vehicle_id in number,
   p_new_status in varchar2
) is
   v_vehicle_count number;
begin
    -- Check if vehicle exists
   select count(*)
     into v_vehicle_count
     from vehicles
    where id = p_vehicle_id;

   if v_vehicle_count = 0 then
      raise_application_error(
         -20001,
         'Vehicle not found with ID: ' || p_vehicle_id
      );
   end if;
   
    -- Update vehicle status
   update vehicles
      set
      status = p_new_status
    where id = p_vehicle_id;

   commit;
exception
   when others then
      rollback;
      raise;
end updatevehiclestatus;
/
 
