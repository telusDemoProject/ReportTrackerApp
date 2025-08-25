package com.mb.app.r.dsp.test.beans;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import com.mb.app.r.dsp.beans.AuthRequestData;
import com.mb.app.r.dsp.beans.AuthResponseData;
import com.mb.app.r.dsp.beans.MarketBean;
import com.mb.app.r.dsp.beans.ReportDataResponse;
import com.mb.app.r.dsp.beans.ReportDelivery;
import com.mb.app.r.dsp.beans.ReportScheduleResponse;
import com.mb.app.r.dsp.beans.RequestData;
import com.mb.app.r.dsp.beans.ScheduleParam;
import com.mb.app.r.dsp.beans.ScheduleResponse;
import com.mb.app.r.dsp.beans.Result;
import com.mb.app.r.dsp.configuration.AppConfiguration;

/**
 * The Test class for testing of bean methods hashcode, setter and getters in
 * project.
 * 
 * @author gsingh5
 */
@Slf4j
public class BeanTest {
    protected List<AbstractBeanTest<?>> list = new LinkedList<>();
    protected List<AbstractBeanTest<?>> listCustom = new LinkedList<>();

    /**
     * Method to iterate through list of beans and perform testing.
     *
     * @throws Exception
     *             the exception
     */
    @Test
    void test() throws Exception {

        for (Iterator<AbstractBeanTest<?>> iterator = list.iterator(); iterator.hasNext();) {
            AbstractBeanTest<?> abstractBeanTest = (AbstractBeanTest<?>) iterator.next();
            log.info("Unit Testing the bean class " + abstractBeanTest.getBeanInstance().getClass());
            abstractBeanTest.equalsAndHashCodeContract_NonBaseEntity();
            abstractBeanTest.getterAndSetterCorrectness();

        }
        for (Iterator<AbstractBeanTest<?>> iterator = list.iterator(); iterator.hasNext();) {
            AbstractBeanTest<?> abstractBeanTest = (AbstractBeanTest<?>) iterator.next();
            log.info("Unit Testing the bean class " + abstractBeanTest.getBeanInstance().getClass());
            abstractBeanTest.equalsAndHashCodeContract();
            abstractBeanTest.getterAndSetterCorrectness();

        }

        for (Iterator<AbstractBeanTest<?>> iterator = listCustom.iterator(); iterator.hasNext();) {
            AbstractBeanTest<?> abstractBeanTest = (AbstractBeanTest<?>) iterator.next();
            log.info("Unit Testing the bean class " + abstractBeanTest.getBeanInstance().getClass());
            abstractBeanTest.equalsAndHashCodeContractCustom();
            abstractBeanTest.getterAndSetterCorrectness();

        }

    }

    /**
     * Sets the up the beans in list.
     */
    @BeforeEach
    void setUp() {
        list.add(new AbstractBeanTest<MarketBean>() {
            @Override
            protected MarketBean getBeanInstance() {
                return new MarketBean();
            }
        });
        list.add(new AbstractBeanTest<AppConfiguration>() {
            @Override
            protected AppConfiguration getBeanInstance() {
                return new AppConfiguration();
            }
        });
        list.add(new AbstractBeanTest<RequestData>() {
            @Override
            protected RequestData getBeanInstance() {
                return new RequestData();
            }
        });
        listCustom.add(new AbstractBeanTest<AuthRequestData>() {
            @Override
            protected AuthRequestData getBeanInstance() {
                return new AuthRequestData();
            }
        });
        listCustom.add(new AbstractBeanTest<AuthResponseData>() {
            @Override
            protected AuthResponseData getBeanInstance() {
                return new AuthResponseData();
            }
        });
        listCustom.add(new AbstractBeanTest<ReportDelivery>() {
            @Override
            protected ReportDelivery getBeanInstance() {
                return new ReportDelivery();
            }
        });
        listCustom.add(new AbstractBeanTest<Result>() {
            @Override
            protected Result getBeanInstance() {
                return new Result();
            }
        });
        listCustom.add(new AbstractBeanTest<ReportDataResponse>() {
            @Override
            protected ReportDataResponse getBeanInstance() {
                return new ReportDataResponse();
            }
        });
        listCustom.add(new AbstractBeanTest<ReportScheduleResponse>() {
            @Override
            protected ReportScheduleResponse getBeanInstance() {
                return new ReportScheduleResponse();
            }
        });
        listCustom.add(new AbstractBeanTest<ScheduleParam>() {
            @Override
            protected ScheduleParam getBeanInstance() {
                return new ScheduleParam();
            }
        });
        listCustom.add(new AbstractBeanTest<ScheduleResponse>() {
            @Override
            protected ScheduleResponse getBeanInstance() {
                return new ScheduleResponse();
            }
        });
    }
}
