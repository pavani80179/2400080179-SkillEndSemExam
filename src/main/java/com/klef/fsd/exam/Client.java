package com.klef.fsd.exam;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name="client")

public class Client
{

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)

private int id;
private String name;
private String status;

@Temporal(TemporalType.DATE)
private Date date;

public Client() {}

public int getId()
{
return id;
}

public void setId(int id)
{
this.id=id;
}

public String getName()
{
return name;
}

public void setName(String name)
{
this.name=name;
}

public String getStatus()
{
return status;
}

public void setStatus(String status)
{
this.status=status;
}

public Date getDate()
{
return date;
}

public void setDate(Date date)
{
this.date=date;
}

}