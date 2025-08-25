# Cadreon Baidu Application RPM configuration file

%define name   cadreon-tradedesk
%define user_name cadreon
%define version   0.0
%define release   0.1

%define dsp_name tradedesk
%define project_name rnb-dsp-tradedesk
%define buildroot %{_topdir}/%{name}-%{version}-root
%define __os_install_post %{nil}

BuildArch:  noarch
BuildRoot:  %{buildroot}
Summary:    Cadreon  Tradedesk
License:    Copyright 2016 Cadreon, Inc.
Name:       %{name}
Version:    %{?VERSION}
Release:    %{?BUILD_NUMBER}
Group:      System Environment/Base

Source1:    %{project_name}.jar
Source2:    %{name}
Source3:    template-%{name}.conf
Source4:    %{dsp_name}_auto_DEEPER.sh
Source5:    %{dsp_name}_manual_DEEPER.sh
Source6:    marketspecification.json
Source9:    headersmapping.json
Source13:    %{dsp_name}_auto_IDF2.sh
Source14:    %{dsp_name}_manual_IDF2.sh
Source15:   createIDFReportparam.json
Source16:   requestparam-idf.json
Source17:    %{dsp_name}_auto_IDF1.sh
Source18:    %{dsp_name}_manual_IDF1.sh
Source19:    %{dsp_name}_auto_IDF3.sh
Source20:    %{dsp_name}_manual_IDF3.sh
Source21:    %{dsp_name}_auto_IDF4.sh
Source22:    %{dsp_name}_manual_IDF4.sh
Source25:    %{dsp_name}_auto_IDF5.sh
Source26:    %{dsp_name}_manual_IDF5.sh


%description
Package containing Cadreon Tradedesk

%prep
exit 0

%build

%install
rm -rf $RPM_BUILD_ROOT
mkdir -p $RPM_BUILD_ROOT/usr/local/%{dsp_name}
mkdir -p $RPM_BUILD_ROOT/usr/local/%{dsp_name}/files
mkdir -p $RPM_BUILD_ROOT/usr/local/%{dsp_name}/output
mkdir -p $RPM_BUILD_ROOT/var/log/%{dsp_name}
mkdir -p $RPM_BUILD_ROOT/etc/cadreon
mkdir -p $RPM_BUILD_ROOT/etc/init.d
install -m 644 %{SOURCE3} $RPM_BUILD_ROOT/etc/cadreon/
install -m 644 %{SOURCE1} $RPM_BUILD_ROOT/usr/local/%{dsp_name}
install -m 644 %{SOURCE4} $RPM_BUILD_ROOT/usr/local/%{dsp_name}
install -m 644 %{SOURCE5} $RPM_BUILD_ROOT/usr/local/%{dsp_name}
install -m 644 %{SOURCE13} $RPM_BUILD_ROOT/usr/local/%{dsp_name}
install -m 644 %{SOURCE14} $RPM_BUILD_ROOT/usr/local/%{dsp_name}
install -m 644 %{SOURCE17} $RPM_BUILD_ROOT/usr/local/%{dsp_name}
install -m 644 %{SOURCE18} $RPM_BUILD_ROOT/usr/local/%{dsp_name}
install -m 644 %{SOURCE19} $RPM_BUILD_ROOT/usr/local/%{dsp_name}
install -m 644 %{SOURCE20} $RPM_BUILD_ROOT/usr/local/%{dsp_name}
install -m 644 %{SOURCE21} $RPM_BUILD_ROOT/usr/local/%{dsp_name}
install -m 644 %{SOURCE22} $RPM_BUILD_ROOT/usr/local/%{dsp_name}
install -m 644 %{SOURCE6} $RPM_BUILD_ROOT/usr/local/%{dsp_name}
install -m 644 %{SOURCE9} $RPM_BUILD_ROOT/usr/local/%{dsp_name}
install -m 644 %{SOURCE15} $RPM_BUILD_ROOT/usr/local/%{dsp_name}
install -m 644 %{SOURCE16} $RPM_BUILD_ROOT/usr/local/%{dsp_name}
install -m 644 %{SOURCE25} $RPM_BUILD_ROOT/usr/local/%{dsp_name}
install -m 644 %{SOURCE26} $RPM_BUILD_ROOT/usr/local/%{dsp_name}
install -m 755 %{SOURCE2} $RPM_BUILD_ROOT/etc/init.d/%{name}



%clean
rm -rf $RPM_BUILD_ROOT

%files
%defattr(-,%{user_name},%{user_name},-)
/usr/local/%{dsp_name}/%{project_name}.jar
/usr/local/%{dsp_name}/%{dsp_name}_auto_DEEPER.sh
/usr/local/%{dsp_name}/%{dsp_name}_manual_DEEPER.sh
/usr/local/%{dsp_name}/%{dsp_name}_auto_IDF1.sh
/usr/local/%{dsp_name}/%{dsp_name}_manual_IDF1.sh
/usr/local/%{dsp_name}/%{dsp_name}_auto_IDF2.sh
/usr/local/%{dsp_name}/%{dsp_name}_manual_IDF2.sh
/usr/local/%{dsp_name}/%{dsp_name}_auto_IDF3.sh
/usr/local/%{dsp_name}/%{dsp_name}_manual_IDF3.sh
/usr/local/%{dsp_name}/%{dsp_name}_auto_IDF4.sh
/usr/local/%{dsp_name}/%{dsp_name}_manual_IDF4.sh
/usr/local/%{dsp_name}/%{dsp_name}_auto_IDF5.sh
/usr/local/%{dsp_name}/%{dsp_name}_manual_IDF5.sh
/usr/local/%{dsp_name}/marketspecification.json
/usr/local/%{dsp_name}/headersmapping.json
/usr/local/%{dsp_name}/createIDFReportparam.json
/usr/local/%{dsp_name}/requestparam-idf.json
/etc/cadreon/template-%{name}.conf
/etc/init.d/%{name}
%dir /var/log/%{dsp_name}

%pre
case "$1" in
  2)
    # This is an upgrade.
    /etc/init.d/%{name} status && /etc/init.d/%{name} stop || echo "%{name} already stopped"
  ;;
esac

%preun
case "$1" in
  0)
    # This is an uninstall.
    /etc/init.d/%{name} status && /etc/init.d/%{name} stop || echo "%{name} already stopped"
  ;;
esac

%post
/etc/init.d/%{name}
mv /usr/local/%{dsp_name}/headersmapping.json /usr/local/%{dsp_name}/files/headersmapping.json
mv /usr/local/%{dsp_name}/marketspecification.json /usr/local/%{dsp_name}/files/marketspecification.json
mv /usr/local/%{dsp_name}/createIDFReportparam.json /usr/local/%{dsp_name}/files/createIDFReportparam.json
mv /usr/local/%{dsp_name}/requestparam-idf.json /usr/local/%{dsp_name}/files/requestparam-idf.json


chmod 755 /usr/local/%{dsp_name}/%{dsp_name}_auto_DEEPER.sh
chmod 755 /usr/local/%{dsp_name}/%{dsp_name}_manual_DEEPER.sh
chmod 755 /usr/local/%{dsp_name}/%{dsp_name}_auto_IDF1.sh
chmod 755 /usr/local/%{dsp_name}/%{dsp_name}_manual_IDF1.sh
chmod 755 /usr/local/%{dsp_name}/%{dsp_name}_auto_IDF2.sh
chmod 755 /usr/local/%{dsp_name}/%{dsp_name}_manual_IDF2.sh
chmod 755 /usr/local/%{dsp_name}/%{dsp_name}_auto_IDF3.sh
chmod 755 /usr/local/%{dsp_name}/%{dsp_name}_manual_IDF3.sh
chmod 755 /usr/local/%{dsp_name}/%{dsp_name}_auto_IDF4.sh
chmod 755 /usr/local/%{dsp_name}/%{dsp_name}_manual_IDF4.sh
chmod 755 /usr/local/%{dsp_name}/%{dsp_name}_auto_IDF5.sh
chmod 755 /usr/local/%{dsp_name}/%{dsp_name}_manual_IDF5.sh


case "$1" in
  1)
    # This is an install.
    /etc/init.d/%{name} status || /etc/init.d/%{name} start
  ;;
  2)
    # This is an upgrade.
    /etc/init.d/%{name} status || /etc/init.d/%{name} start
esac
%changelog
